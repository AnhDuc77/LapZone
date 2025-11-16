package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.BrandDto;
import com.lapzone.lapzone.dto.CreateBrandRequest;
import com.lapzone.lapzone.entity.Brand;
import com.lapzone.lapzone.repository.BrandRepository;
import com.lapzone.lapzone.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final ProductRepository productRepository;

    public List<BrandDto> getAllBrands() {
        return brandRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<BrandDto> getTopBrands(int limit) {
        List<Brand> brands = brandRepository.findAll();
        // Limit and sort by createdAt DESC
        return brands.stream()
                .sorted((a, b) -> {
                    if (a.getCreatedAt() == null && b.getCreatedAt() == null) return 0;
                    if (a.getCreatedAt() == null) return 1;
                    if (b.getCreatedAt() == null) return -1;
                    return b.getCreatedAt().compareTo(a.getCreatedAt());
                })
                .limit(limit)
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public BrandDto getBrandById(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        return mapToDto(brand);
    }

    public BrandDto getBrandByName(String name) {
        Brand brand = brandRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        return mapToDto(brand);
    }

    @Transactional
    public BrandDto createBrand(CreateBrandRequest request) {
        if (brandRepository.existsByName(request.getName())) {
            throw new RuntimeException("Brand name already exists");
        }

        Brand brand = new Brand();
        brand.setName(request.getName());
        brand.setDescription(request.getDescription());
        brand.setLogo(request.getLogo());
        brand.setWebsite(request.getWebsite());

        Brand saved = brandRepository.save(brand);
        return mapToDto(saved);
    }

    @Transactional
    public BrandDto updateBrand(Long id, CreateBrandRequest request) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        // Check if name is being changed and if new name already exists
        if (!brand.getName().equals(request.getName()) && brandRepository.existsByName(request.getName())) {
            throw new RuntimeException("Brand name already exists");
        }

        brand.setName(request.getName());
        brand.setDescription(request.getDescription());
        brand.setLogo(request.getLogo());
        brand.setWebsite(request.getWebsite());

        Brand updated = brandRepository.save(brand);
        return mapToDto(updated);
    }

    @Transactional
    public void deleteBrand(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        // Check if brand is referenced in products
        long productCount = productRepository.countByBrandId(id);
        if (productCount > 0) {
            throw new RuntimeException("Không thể xóa thương hiệu vì đang được sử dụng trong " + productCount + " sản phẩm");
        }

        brandRepository.delete(brand);
    }

    private BrandDto mapToDto(Brand brand) {
        BrandDto dto = new BrandDto();
        dto.setId(brand.getId());
        dto.setName(brand.getName());
        dto.setDescription(brand.getDescription());
        dto.setLogo(brand.getLogo());
        dto.setWebsite(brand.getWebsite());
        dto.setCreatedAt(brand.getCreatedAt());
        dto.setUpdatedAt(brand.getUpdatedAt());
        return dto;
    }
}

