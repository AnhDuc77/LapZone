package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUserId(Long userId);
    Optional<Cart> findByUserIdAndProductId(Long userId, Long productId);
    Optional<Cart> findByUserIdAndProductIdAndVariantId(Long userId, Long productId, Long variantId);
    List<Cart> findByProductId(Long productId);
    void deleteByUserId(Long userId);
    void deleteByVariantId(Long variantId);
    void deleteByProductId(Long productId);
    long countByUserId(Long userId);
    long countByProductId(Long productId);
}


