package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.ProductVariantDto;
import com.lapzone.lapzone.service.ProductVariantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products/{productId}/variants")
@RequiredArgsConstructor
public class ProductVariantController {
    private final ProductVariantService variantService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductVariantDto>>> getProductVariants(@PathVariable Long productId) {
        List<ProductVariantDto> variants = variantService.getProductVariants(productId);
        return ResponseEntity.ok(ApiResponse.success(variants));
    }

    @GetMapping("/{variantId}")
    public ResponseEntity<ApiResponse<ProductVariantDto>> getVariantById(@PathVariable Long variantId) {
        try {
            ProductVariantDto variant = variantService.getVariantById(variantId);
            return ResponseEntity.ok(ApiResponse.success(variant));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<ApiResponse<ProductVariantDto>> createVariant(
            @PathVariable Long productId,
            @Valid @RequestBody ProductVariantDto request
    ) {
        try {
            ProductVariantDto variant = variantService.createVariant(productId, request);
            return ResponseEntity.ok(ApiResponse.success("Variant created successfully", variant));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{variantId}")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<ApiResponse<ProductVariantDto>> updateVariant(
            @PathVariable Long variantId,
            @Valid @RequestBody ProductVariantDto request
    ) {
        try {
            ProductVariantDto variant = variantService.updateVariant(variantId, request);
            return ResponseEntity.ok(ApiResponse.success("Variant updated successfully", variant));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{variantId}")
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteVariant(@PathVariable Long variantId) {
        try {
            variantService.deleteVariant(variantId);
            return ResponseEntity.ok(ApiResponse.success("Variant deleted successfully", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

