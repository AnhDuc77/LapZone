package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProductIdOrderByOrderIndexAsc(Long productId);
    void deleteByProductId(Long productId);
}


