package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Page<Review> findByProductIdOrderByCreatedAtDesc(Long productId, Pageable pageable);
    List<Review> findByProductId(Long productId);
    
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.product.id = :productId")
    Double getAverageRatingByProductId(@Param("productId") Long productId);
    
    @Query("SELECT COUNT(r) FROM Review r WHERE r.product.id = :productId")
    Long getReviewCountByProductId(@Param("productId") Long productId);
    
    @Query("SELECT COUNT(r) FROM Review r WHERE r.user.id = :userId")
    Long getReviewCountByUserId(@Param("userId") Long userId);
    
    // Kiểm tra user đã mua sản phẩm chưa
    @Query("SELECT COUNT(o) > 0 FROM Order o JOIN o.items oi WHERE o.user.id = :userId AND oi.product.id = :productId AND o.status = 'DELIVERED'")
    Boolean hasUserPurchasedProduct(@Param("userId") Long userId, @Param("productId") Long productId);
    
    // Lấy order để verify review
    @Query("SELECT o FROM Order o JOIN o.items oi WHERE o.user.id = :userId AND oi.product.id = :productId AND o.status = 'DELIVERED' ORDER BY o.createdAt DESC")
    List<com.lapzone.lapzone.entity.Order> findUserOrdersForProduct(@Param("userId") Long userId, @Param("productId") Long productId);
}


