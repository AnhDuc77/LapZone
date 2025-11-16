package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.CreateOrderRequest;
import com.lapzone.lapzone.dto.CreateNotificationRequest;
import com.lapzone.lapzone.dto.OrderDto;
import com.lapzone.lapzone.dto.OrderItemDto;
import com.lapzone.lapzone.dto.OrderTrackingDto;
import com.lapzone.lapzone.entity.*;
import com.lapzone.lapzone.repository.AddressRepository;
import com.lapzone.lapzone.repository.CartRepository;
import com.lapzone.lapzone.repository.OrderRepository;
import com.lapzone.lapzone.repository.OrderTrackingRepository;
import com.lapzone.lapzone.repository.UserRepository;
import com.lapzone.lapzone.repository.ProductRepository;
import com.lapzone.lapzone.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final OrderTrackingRepository trackingRepository;
    private final NotificationService notificationService;
    private final EmailService emailService;
    private final ProductRepository productRepository;
    private final ProductVariantRepository productVariantRepository;

    @Transactional
    public OrderDto createOrder(Long userId, CreateOrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Cart> cartItems = cartRepository.findByUserId(userId).stream()
                .filter(cart -> request.getCartItemIds().contains(cart.getId()))
                .collect(Collectors.toList());

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setShippingName(request.getShippingName());
        order.setShippingPhone(request.getShippingPhone());
        
        // Set shipping address từ addressId nếu có
        if (request.getShippingAddressId() != null) {
            Address shippingAddress = addressRepository.findById(request.getShippingAddressId())
                    .orElseThrow(() -> new RuntimeException("Shipping address not found"));
            order.setShippingAddress(shippingAddress);
        }
        
        order.setPaymentMethod(request.getPaymentMethod() != null ? request.getPaymentMethod() : "COD");
        order.setPaymentStatus("PENDING");
        order.setNotes(request.getNotes());
        order.setStatus(Order.OrderStatus.PENDING);
        order.setCurrentTrackingStatus(OrderTracking.TrackingStatus.ORDER_PLACED);

        // Initialize items list
        order.setItems(new java.util.ArrayList<>());

        BigDecimal total = BigDecimal.ZERO;
        for (Cart cart : cartItems) {
            // Check stock - từ variant nếu có, không thì từ product
            int availableStock = cart.getVariant() != null 
                ? cart.getVariant().getStockQuantity() 
                : cart.getProduct().getStockQuantity();
            
            if (availableStock < cart.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + cart.getProduct().getName());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cart.getProduct());
            orderItem.setVariant(cart.getVariant()); // Thêm variant
            orderItem.setQuantity(cart.getQuantity());
            // Sử dụng giá từ variant nếu có, không thì dùng giá product
            BigDecimal itemPrice = cart.getVariant() != null && cart.getVariant().getPrice() != null
                    ? cart.getVariant().getPrice()
                    : cart.getProduct().getPrice();
            orderItem.setPrice(itemPrice);
            orderItem.setProductName(cart.getProduct().getName());

            // Add order item to order's items list
            order.getItems().add(orderItem);

            BigDecimal itemTotal = itemPrice.multiply(BigDecimal.valueOf(cart.getQuantity()));
            total = total.add(itemTotal);

            // Update stock - từ variant nếu có, không thì từ product
            if (cart.getVariant() != null) {
                cart.getVariant().setStockQuantity(cart.getVariant().getStockQuantity() - cart.getQuantity());
                productVariantRepository.save(cart.getVariant());
            } else {
                cart.getProduct().setStockQuantity(cart.getProduct().getStockQuantity() - cart.getQuantity());
            }
            cart.getProduct().setSoldCount(cart.getProduct().getSoldCount() + cart.getQuantity());
            productRepository.save(cart.getProduct());
        }

        order.setTotal(total);
        order.setShippingFee(total.compareTo(new BigDecimal("5000000")) >= 0 ? BigDecimal.ZERO : new BigDecimal("50000"));
        order.setDiscount(BigDecimal.ZERO);

        Order saved = orderRepository.save(order);

        // Tạo tracking đầu tiên
        OrderTracking initialTracking = new OrderTracking();
        initialTracking.setOrder(saved);
        initialTracking.setStatus(OrderTracking.TrackingStatus.ORDER_PLACED);
        initialTracking.setDescription("Đơn hàng đã được đặt thành công");
        trackingRepository.save(initialTracking);

        // Clear cart items
        cartItems.forEach(cart -> cartRepository.delete(cart));

        // Tạo notification cho customer
        notificationService.createOrderNotification(userId, saved.getId(), saved.getOrderNumber());

        // Gửi email xác nhận cho customer
        emailService.sendOrderConfirmationEmail(user, saved.getOrderNumber());

        // Gửi thông báo cho tất cả admin và employee về đơn hàng mới
        List<User> adminAndEmployees = userRepository.findByRoleIn(
            List.of(User.Role.ADMIN, User.Role.EMPLOYEE)
        );
        for (User adminOrEmployee : adminAndEmployees) {
            CreateNotificationRequest adminNotif = new CreateNotificationRequest();
            adminNotif.setUserId(adminOrEmployee.getId());
            adminNotif.setType("ORDER");
            adminNotif.setTitle("Đơn hàng mới");
            adminNotif.setMessage("Có đơn hàng mới #" + saved.getOrderNumber() + " từ " + user.getName());
            adminNotif.setActionUrl("/admin/orders/" + saved.getId());
            adminNotif.setIsGlobal(false);
            notificationService.createNotification(adminNotif);
        }

        return mapToDto(saved);
    }

    public Page<OrderDto> getUserOrders(Long userId, Pageable pageable) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable).map(this::mapToDto);
    }

    public OrderDto getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return mapToDto(order);
    }

    public Order getOrderByNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Transactional
    public OrderDto updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        Order updated = orderRepository.save(order);
        
        // Gửi thông báo cho customer về thay đổi trạng thái
        User customer = order.getUser();
        CreateNotificationRequest customerNotif = new CreateNotificationRequest();
        customerNotif.setUserId(customer.getId());
        customerNotif.setType("ORDER");
        customerNotif.setTitle("Cập nhật đơn hàng");
        customerNotif.setMessage("Đơn hàng #" + order.getOrderNumber() + " đã được cập nhật trạng thái: " + getStatusText(status));
        customerNotif.setActionUrl("/app/profile?tab=orders");
        customerNotif.setIsGlobal(false);
        notificationService.createNotification(customerNotif);
        
        // Gửi email thông báo cho customer
        emailService.sendOrderStatusUpdateEmail(customer, order.getOrderNumber(), getStatusText(status));
        
        return mapToDto(updated);
    }
    
    private String getStatusText(Order.OrderStatus status) {
        switch (status) {
            case PENDING: return "Chờ xử lý";
            case PROCESSING: return "Đang xử lý";
            case SHIPPED: return "Đang giao hàng";
            case DELIVERED: return "Đã giao hàng";
            case CANCELLED: return "Đã hủy";
            default: return status.name();
        }
    }

    public Page<OrderDto> getAllOrders(Pageable pageable) {
        return orderRepository.findAllByOrderByCreatedAtDesc(pageable).map(this::mapToDto);
    }

    public Page<OrderDto> getOrdersByStatus(Order.OrderStatus status, Pageable pageable) {
        return orderRepository.findByStatusOrderByCreatedAtDesc(status, pageable).map(this::mapToDto);
    }

    public Page<OrderDto> searchOrdersByOrderNumber(String orderNumber, Pageable pageable) {
        return orderRepository.findByOrderNumberContainingIgnoreCaseOrderByCreatedAtDesc(orderNumber, pageable).map(this::mapToDto);
    }

    @Transactional
    public OrderDto cancelOrder(Long orderId, Long userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        // Check if order belongs to user
        if (!order.getUser().getId().equals(userId)) {
            throw new RuntimeException("You don't have permission to cancel this order");
        }
        
        // Only allow cancellation for PENDING and PROCESSING orders
        if (order.getStatus() != Order.OrderStatus.PENDING && 
            order.getStatus() != Order.OrderStatus.PROCESSING) {
            throw new RuntimeException("Order can only be cancelled when status is PENDING or PROCESSING");
        }
        
        // Update order status
        order.setStatus(Order.OrderStatus.CANCELLED);
        order.setCurrentTrackingStatus(OrderTracking.TrackingStatus.CANCELLED);
        
        // Restore stock for cancelled items
        for (OrderItem item : order.getItems()) {
            if (item.getVariant() != null) {
                item.getVariant().setStockQuantity(
                    item.getVariant().getStockQuantity() + item.getQuantity()
                );
            } else {
                item.getProduct().setStockQuantity(
                    item.getProduct().getStockQuantity() + item.getQuantity()
                );
            }
        }
        
        Order saved = orderRepository.save(order);
        
        // Create tracking record
        OrderTracking tracking = new OrderTracking();
        tracking.setOrder(saved);
        tracking.setStatus(OrderTracking.TrackingStatus.CANCELLED);
        tracking.setDescription("Đơn hàng đã được hủy bởi khách hàng");
        trackingRepository.save(tracking);
        
        // Send notification
        CreateNotificationRequest notifRequest = new CreateNotificationRequest();
        notifRequest.setUserId(userId);
        notifRequest.setType("ORDER");
        notifRequest.setTitle("Đơn hàng đã được hủy");
        notifRequest.setMessage("Đơn hàng #" + order.getOrderNumber() + " đã được hủy thành công.");
        notifRequest.setActionUrl("/app/profile?tab=orders");
        notifRequest.setIsGlobal(false);
        notificationService.createNotification(notifRequest);
        
        return mapToDto(saved);
    }

    private OrderDto mapToDto(Order order) {
        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setTotal(order.getTotal());
        dto.setShippingFee(order.getShippingFee());
        dto.setDiscount(order.getDiscount());
        dto.setStatus(order.getStatus().name());
        if (order.getShippingAddress() != null) {
            dto.setShippingAddress(order.getShippingAddress().getFullAddress());
        }
        dto.setShippingPhone(order.getShippingPhone());
        dto.setShippingName(order.getShippingName());
        dto.setPaymentMethod(order.getPaymentMethod());
        dto.setPaymentStatus(order.getPaymentStatus());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());

        // User info for admin
        if (order.getUser() != null) {
            dto.setUserId(order.getUser().getId());
            dto.setUserName(order.getUser().getName());
            dto.setUserEmail(order.getUser().getEmail());
        }

        if (order.getItems() != null) {
            dto.setItems(order.getItems().stream()
                    .map(item -> {
                        OrderItemDto itemDto = new OrderItemDto();
                        itemDto.setId(item.getId());
                        itemDto.setProductId(item.getProduct().getId());
                        itemDto.setProductName(item.getProductName());
                        if (item.getVariant() != null && item.getVariant().getImageUrl() != null) {
                            itemDto.setProductImage(item.getVariant().getImageUrl());
                        } else if (item.getProduct().getImages() != null && !item.getProduct().getImages().isEmpty()) {
                            itemDto.setProductImage(item.getProduct().getImages().get(0).getUrl());
                        }
                        itemDto.setQuantity(item.getQuantity());
                        itemDto.setPrice(item.getPrice());
                        itemDto.setSubtotal(item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
                        return itemDto;
                    })
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}


