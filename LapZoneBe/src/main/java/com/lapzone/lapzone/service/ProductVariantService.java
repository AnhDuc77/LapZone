package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.ProductVariantDto;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.ProductVariant;
import com.lapzone.lapzone.repository.ProductRepository;
import com.lapzone.lapzone.repository.ProductVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductVariantService {
    private final ProductVariantRepository variantRepository;
    private final ProductRepository productRepository;

    public List<ProductVariantDto> getProductVariants(Long productId) {
        return variantRepository.findByProductIdAndIsActiveTrue(productId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public ProductVariantDto getVariantById(Long variantId) {
        ProductVariant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));
        return mapToDto(variant);
    }

    @Transactional
    public ProductVariantDto createVariant(Long productId, ProductVariantDto dto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        ProductVariant variant = new ProductVariant();
        variant.setProduct(product);
        variant.setColor(dto.getColor());
        variant.setRam(dto.getRam());
        variant.setStorage(dto.getStorage());
        variant.setVariantName(generateVariantName(dto.getColor(), dto.getRam(), dto.getStorage()));
        variant.setSku(dto.getSku() != null ? dto.getSku() : generateSKU(productId, dto));
        variant.setPrice(dto.getPrice());
        variant.setStockQuantity(dto.getStockQuantity() != null ? dto.getStockQuantity() : 0);
        variant.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);
        variant.setImageUrl(dto.getImageUrl());

        ProductVariant saved = variantRepository.save(variant);
        return mapToDto(saved);
    }

    @Transactional
    public ProductVariantDto updateVariant(Long variantId, ProductVariantDto dto) {
        ProductVariant variant = variantRepository.findById(variantId)
                .orElseThrow(() -> new RuntimeException("Variant not found"));

        if (dto.getColor() != null) variant.setColor(dto.getColor());
        if (dto.getRam() != null) variant.setRam(dto.getRam());
        if (dto.getStorage() != null) variant.setStorage(dto.getStorage());
        if (dto.getPrice() != null) variant.setPrice(dto.getPrice());
        if (dto.getStockQuantity() != null) variant.setStockQuantity(dto.getStockQuantity());
        if (dto.getIsActive() != null) variant.setIsActive(dto.getIsActive());
        if (dto.getImageUrl() != null) variant.setImageUrl(dto.getImageUrl());

        variant.setVariantName(generateVariantName(variant.getColor(), variant.getRam(), variant.getStorage()));

        ProductVariant updated = variantRepository.save(variant);
        return mapToDto(updated);
    }

    @Transactional
    public void deleteVariant(Long variantId) {
        variantRepository.deleteById(variantId);
    }

    private String generateVariantName(String color, String ram, String storage) {
        return String.format("%s - %s - %s", color, ram, storage);
    }

    private String generateSKU(Long productId, ProductVariantDto dto) {
        return String.format("LZ-%d-%s-%s-%s",
                productId,
                dto.getColor() != null ? dto.getColor().substring(0, Math.min(3, dto.getColor().length())).toUpperCase() : "DEF",
                dto.getRam() != null ? dto.getRam().replace("GB", "") : "0",
                dto.getStorage() != null ? dto.getStorage().replace("GB", "").replace("TB", "000") : "0");
    }

    private ProductVariantDto mapToDto(ProductVariant variant) {
        ProductVariantDto dto = new ProductVariantDto();
        dto.setId(variant.getId());
        dto.setProductId(variant.getProduct().getId());
        dto.setVariantName(variant.getVariantName());
        dto.setColor(variant.getColor());
        dto.setRam(variant.getRam());
        dto.setStorage(variant.getStorage());
        dto.setSku(variant.getSku());
        dto.setPrice(variant.getPrice());
        dto.setStockQuantity(variant.getStockQuantity());
        dto.setIsActive(variant.getIsActive());
        dto.setImageUrl(variant.getImageUrl());
        return dto;
    }
}

