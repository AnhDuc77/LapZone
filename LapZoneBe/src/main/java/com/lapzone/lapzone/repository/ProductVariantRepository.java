package com.lapzone.lapzone.repository;

import com.lapzone.lapzone.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {
    List<ProductVariant> findByProductId(Long productId);
    List<ProductVariant> findByProductIdAndIsActiveTrue(Long productId);
    Optional<ProductVariant> findBySku(String sku);
    Optional<ProductVariant> findByProductIdAndColorAndRamAndStorage(
        Long productId, String color, String ram, String storage
    );
}

