package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.CartDto;
import com.lapzone.lapzone.entity.Cart;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.ProductVariant;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.CartRepository;
import com.lapzone.lapzone.repository.ProductRepository;
import com.lapzone.lapzone.repository.ProductVariantRepository;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductVariantRepository variantRepository;

    public List<CartDto> getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public CartDto addToCart(Long userId, Long productId, Long variantId, Integer quantity) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        ProductVariant variant = null;
        if (variantId != null) {
            variant = variantRepository.findById(variantId)
                    .orElseThrow(() -> new RuntimeException("Variant not found"));
            if (variant.getStockQuantity() < quantity) {
                throw new RuntimeException("Insufficient stock for variant");
            }
        } else {
            if (product.getStockQuantity() < quantity) {
                throw new RuntimeException("Insufficient stock");
            }
        }

        // Tìm cart item với cùng product và variant
        Cart cart = variantId != null
                ? cartRepository.findByUserIdAndProductIdAndVariantId(userId, productId, variantId).orElse(null)
                : cartRepository.findByUserIdAndProductId(userId, productId).orElse(null);

        if (cart != null) {
            cart.setQuantity(cart.getQuantity() + quantity);
        } else {
            cart = new Cart();
            cart.setUser(user);
            cart.setProduct(product);
            cart.setVariant(variant);
            cart.setQuantity(quantity);
        }

        Cart saved = cartRepository.save(cart);
        return mapToDto(saved);
    }

    @Transactional
    public CartDto updateCartItem(Long cartId, Integer quantity) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        // Kiểm tra stock từ variant nếu có, không thì từ product
        if (cart.getVariant() != null) {
            if (cart.getVariant().getStockQuantity() < quantity) {
                throw new RuntimeException("Insufficient stock for variant");
            }
        } else {
            if (cart.getProduct().getStockQuantity() < quantity) {
                throw new RuntimeException("Insufficient stock");
            }
        }

        cart.setQuantity(quantity);
        Cart updated = cartRepository.save(cart);
        return mapToDto(updated);
    }

    @Transactional
    public void removeFromCart(Long cartId) {
        cartRepository.deleteById(cartId);
    }

    @Transactional
    public void clearCart(Long userId) {
        cartRepository.deleteByUserId(userId);
    }

    public long getCartCount(Long userId) {
        return cartRepository.countByUserId(userId);
    }

    private CartDto mapToDto(Cart cart) {
        CartDto dto = new CartDto();
        dto.setId(cart.getId());
        dto.setProductId(cart.getProduct().getId());
        dto.setProductName(cart.getProduct().getName());
        
        // Get image từ variant nếu có, không thì từ product
        if (cart.getVariant() != null && cart.getVariant().getImageUrl() != null) {
            dto.setProductImage(cart.getVariant().getImageUrl());
        } else if (cart.getProduct().getImages() != null && !cart.getProduct().getImages().isEmpty()) {
            dto.setProductImage(cart.getProduct().getImages().get(0).getUrl());
        }
        
        // Sử dụng giá từ variant nếu có
        BigDecimal price = cart.getVariant() != null && cart.getVariant().getPrice() != null
                ? cart.getVariant().getPrice()
                : cart.getProduct().getPrice();
        dto.setPrice(price);
        dto.setQuantity(cart.getQuantity());
        dto.setSubtotal(price.multiply(BigDecimal.valueOf(cart.getQuantity())));
        
        // Set stock quantity từ variant nếu có, không thì từ product
        Integer stockQuantity = cart.getVariant() != null 
                ? cart.getVariant().getStockQuantity() 
                : cart.getProduct().getStockQuantity();
        dto.setStockQuantity(stockQuantity);
        
        return dto;
    }
}


