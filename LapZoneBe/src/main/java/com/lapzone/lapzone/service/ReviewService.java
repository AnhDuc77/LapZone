package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.CreateReviewRequest;
import com.lapzone.lapzone.dto.ReviewDto;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.Review;
import com.lapzone.lapzone.entity.User;
import com.lapzone.lapzone.repository.ProductRepository;
import com.lapzone.lapzone.repository.ReviewRepository;
import com.lapzone.lapzone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final NotificationService notificationService;

    @Transactional
    public ReviewDto createReview(Long userId, Long productId, CreateReviewRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Kiểm tra user đã mua sản phẩm chưa
        Boolean hasPurchased = reviewRepository.hasUserPurchasedProduct(userId, productId);
        if (hasPurchased == null || !hasPurchased) {
            throw new RuntimeException("You can only review products you have purchased");
        }

        // Lấy order để link với review
        List<com.lapzone.lapzone.entity.Order> orders = reviewRepository.findUserOrdersForProduct(userId, productId);
        com.lapzone.lapzone.entity.Order order = orders.isEmpty() ? null : orders.get(0);

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setOrder(order);
        review.setRating(request.getRating());
        review.setComment(request.getComment());
        review.setVerifiedPurchase(true); // Đã verify vì đã kiểm tra purchase
        review.setHelpful(0);

        Review saved = reviewRepository.save(review);

        // Update product rating
        updateProductRating(productId);

        // Send notification to admins and employees
        try {
            List<User> adminsAndEmployees = userRepository.findByRoleIn(
                List.of(User.Role.ADMIN, User.Role.EMPLOYEE)
            );
            for (User adminOrEmployee : adminsAndEmployees) {
                com.lapzone.lapzone.dto.CreateNotificationRequest notifRequest = 
                    new com.lapzone.lapzone.dto.CreateNotificationRequest();
                notifRequest.setUserId(adminOrEmployee.getId());
                notifRequest.setType("REVIEW");
                notifRequest.setTitle("Đánh giá mới");
                notifRequest.setMessage(user.getName() + " đã đánh giá sản phẩm: " + product.getName());
                notifRequest.setActionUrl("/app/products/" + productId + "#reviews");
                notifRequest.setIsGlobal(false);
                notificationService.createNotification(notifRequest);
            }
        } catch (Exception e) {
            // Log error but don't fail the review creation
            System.err.println("Error creating review notification: " + e.getMessage());
        }

        return mapToDto(saved);
    }

    public Page<ReviewDto> getProductReviews(Long productId, Pageable pageable) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId, pageable).map(this::mapToDto);
    }

    @Transactional
    public void updateProductRating(Long productId) {
        Double avgRating = reviewRepository.getAverageRatingByProductId(productId);
        Long reviewCount = reviewRepository.getReviewCountByProductId(productId);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setRating(avgRating != null ? avgRating : 0.0);
        product.setReviewCount(reviewCount != null ? reviewCount.intValue() : 0);
        productRepository.save(product);
    }

    @Transactional
    public ReviewDto updateHelpful(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        review.setHelpful(review.getHelpful() + 1);
        Review updated = reviewRepository.save(review);
        return mapToDto(updated);
    }

    private ReviewDto mapToDto(Review review) {
        ReviewDto dto = new ReviewDto();
        dto.setId(review.getId());
        dto.setUserId(review.getUser().getId());
        dto.setUserName(review.getUser().getName());
        dto.setProductId(review.getProduct().getId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setVerified(review.getVerifiedPurchase()); // Map verifiedPurchase to verified
        dto.setHelpful(review.getHelpful());
        dto.setCreatedAt(review.getCreatedAt());
        return dto;
    }
}


