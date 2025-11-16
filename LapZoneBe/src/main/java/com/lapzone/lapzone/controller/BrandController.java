package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.dto.BrandDto;
import com.lapzone.lapzone.dto.CreateBrandRequest;
import com.lapzone.lapzone.service.BrandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<BrandDto>>> getAllBrands(
            @RequestParam(required = false) Integer limit
    ) {
        if (limit != null && limit > 0) {
            return ResponseEntity.ok(ApiResponse.success(brandService.getTopBrands(limit)));
        }
        return ResponseEntity.ok(ApiResponse.success(brandService.getAllBrands()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BrandDto>> getBrandById(@PathVariable Long id) {
        try {
            BrandDto brand = brandService.getBrandById(id);
            return ResponseEntity.ok(ApiResponse.success(brand));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse<BrandDto>> getBrandByName(@PathVariable String name) {
        try {
            BrandDto brand = brandService.getBrandByName(name);
            return ResponseEntity.ok(ApiResponse.success(brand));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BrandDto>> createBrand(@Valid @RequestBody CreateBrandRequest request) {
        try {
            BrandDto brand = brandService.createBrand(request);
            return ResponseEntity.ok(ApiResponse.success("Brand created successfully", brand));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BrandDto>> updateBrand(@PathVariable Long id, @Valid @RequestBody CreateBrandRequest request) {
        try {
            BrandDto brand = brandService.updateBrand(id, request);
            return ResponseEntity.ok(ApiResponse.success("Brand updated successfully", brand));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteBrand(@PathVariable Long id) {
        try {
            brandService.deleteBrand(id);
            return ResponseEntity.ok(ApiResponse.success("Brand deleted successfully", null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}

