package com.lapzone.lapzone.service;

import com.lapzone.lapzone.dto.ProductDto;
import com.lapzone.lapzone.dto.ProductSpecDto;
import com.lapzone.lapzone.dto.ProductVariantDto;
import com.lapzone.lapzone.entity.Category;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.ProductImage;
import com.lapzone.lapzone.entity.ProductSpecification;
import com.lapzone.lapzone.entity.ProductVariant;
import com.lapzone.lapzone.dto.CreateProductRequest;
import com.lapzone.lapzone.dto.ProductSpecRequest;
import com.lapzone.lapzone.dto.ProductVariantRequest;
import com.lapzone.lapzone.entity.Brand;
import com.lapzone.lapzone.repository.BrandRepository;
import com.lapzone.lapzone.repository.CartRepository;
import com.lapzone.lapzone.repository.CategoryRepository;
import com.lapzone.lapzone.repository.OrderItemRepository;
import com.lapzone.lapzone.repository.ProductImageRepository;
import com.lapzone.lapzone.repository.ProductRepository;
import com.lapzone.lapzone.repository.ProductSpecificationRepository;
import com.lapzone.lapzone.repository.ProductVariantRepository;
import com.lapzone.lapzone.repository.QuestionRepository;
import com.lapzone.lapzone.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final ProductImageRepository productImageRepository;
    private final ProductVariantRepository productVariantRepository;
    private final ProductSpecificationRepository productSpecificationRepository;
    private final CartRepository cartRepository;
    private final OrderItemRepository orderItemRepository;
    private final ReviewRepository reviewRepository;
    private final QuestionRepository questionRepository;

    public Page<ProductDto> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(this::mapToDto);
    }

    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToDto(product);
    }

    public Page<ProductDto> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryId(categoryId, pageable).map(this::mapToDto);
    }

    public Page<ProductDto> getProductsByBrand(Long brandId, Pageable pageable) {
        return productRepository.findByBrandId(brandId, pageable).map(this::mapToDto);
    }

    public Page<ProductDto> getProductsByBrandName(String brandName, Pageable pageable) {
        return productRepository.findByBrandName(brandName, pageable).map(this::mapToDto);
    }

    public Page<ProductDto> searchProducts(String keyword, Pageable pageable) {
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable).map(this::mapToDto);
    }

    public Page<ProductDto> filterProducts(Long brandId, BigDecimal minPrice, BigDecimal maxPrice, Long categoryId, Pageable pageable) {
        return productRepository.findByFilters(brandId, minPrice, maxPrice, categoryId, pageable).map(this::mapToDto);
    }

    public List<ProductDto> getFeaturedProducts() {
        return productRepository.findTop10ByOrderByCreatedAtDesc().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<ProductDto> getBestSellingProducts() {
        return productRepository.findTop10ByOrderBySoldCountDesc().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private ProductDto mapToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setOriginalPrice(product.getOriginalPrice());
        dto.setDiscount(product.getDiscount());
        if (product.getBrand() != null) {
            dto.setBrand(product.getBrand().getName());
        }
        dto.setStockQuantity(product.getStockQuantity());
        dto.setSoldCount(product.getSoldCount());
        dto.setRating(product.getRating());
        dto.setReviewCount(product.getReviewCount());
        dto.setIsActive(product.getIsActive());
        
        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
            dto.setCategoryName(product.getCategory().getName());
        }

        if (product.getImages() != null) {
            dto.setImages(product.getImages().stream()
                    .sorted((a, b) -> Integer.compare(a.getOrderIndex(), b.getOrderIndex()))
                    .map(ProductImage::getUrl)
                    .collect(Collectors.toList()));
        }

        if (product.getSpecifications() != null) {
            dto.setSpecifications(product.getSpecifications().stream()
                    .map(spec -> new ProductSpecDto(spec.getName(), spec.getValue(), spec.getCategory()))
                    .collect(Collectors.toList()));
        }

        if (product.getVariants() != null) {
            dto.setVariants(product.getVariants().stream()
                    .filter(v -> v.getIsActive())
                    .map(v -> {
                        ProductVariantDto variantDto = new ProductVariantDto();
                        variantDto.setId(v.getId());
                        variantDto.setColor(v.getColor());
                        variantDto.setRam(v.getRam());
                        variantDto.setStorage(v.getStorage());
                        variantDto.setPrice(v.getPrice());
                        variantDto.setStockQuantity(v.getStockQuantity());
                        variantDto.setSku(v.getSku());
                        variantDto.setImageUrl(v.getImageUrl());
                        return variantDto;
                    })
                    .collect(Collectors.toList()));
        }

        dto.setCreatedAt(product.getCreatedAt());
        return dto;
    }

    @Transactional
    public ProductDto createProduct(CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setOriginalPrice(request.getOriginalPrice());
        product.setDiscount(request.getDiscount());
        product.setStockQuantity(request.getStockQuantity());
        product.setSoldCount(0);
        product.setRating(0.0);
        product.setReviewCount(0);
        product.setIsActive(request.getIsActive() != null ? request.getIsActive() : true);
        product.setCreatedAt(java.time.LocalDateTime.now());

        // Set Brand
        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        product.setBrand(brand);

        // Set Category if provided
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        // Save product first
        product = productRepository.save(product);

        // Save variants
        if (request.getVariants() != null && !request.getVariants().isEmpty()) {
            int variantIndex = 1;
            for (ProductVariantRequest variantRequest : request.getVariants()) {
                ProductVariant variant = new ProductVariant();
                variant.setProduct(product);
                variant.setVariantName(variantRequest.getVariantName());
                variant.setColor(variantRequest.getColor());
                variant.setRam(variantRequest.getRam());
                variant.setStorage(variantRequest.getStorage());
                
                // Generate SKU if not provided
                String sku = variantRequest.getSku();
                if (sku == null || sku.trim().isEmpty()) {
                    sku = generateUniqueSku(product.getId(), variantIndex);
                } else {
                    // Check if SKU already exists (and not for current product's variants)
                    Optional<ProductVariant> existingVariant = productVariantRepository.findBySku(sku);
                    if (existingVariant.isPresent() && !existingVariant.get().getProduct().getId().equals(product.getId())) {
                        // SKU exists for another product, generate new one
                        sku = generateUniqueSku(product.getId(), variantIndex);
                    }
                }
                variant.setSku(sku);
                
                variant.setPrice(variantRequest.getPrice() != null ? variantRequest.getPrice() : product.getPrice());
                variant.setStockQuantity(variantRequest.getStockQuantity() != null ? variantRequest.getStockQuantity() : 0);
                variant.setIsActive(variantRequest.getIsActive() != null ? variantRequest.getIsActive() : true);
                variant.setImageUrl(variantRequest.getImageUrl());
                productVariantRepository.save(variant);
                variantIndex++;
            }
        }

        // Save specifications
        if (request.getSpecifications() != null && !request.getSpecifications().isEmpty()) {
            for (ProductSpecRequest specRequest : request.getSpecifications()) {
                ProductSpecification spec = new ProductSpecification();
                spec.setProduct(product);
                spec.setName(specRequest.getName());
                spec.setValue(specRequest.getValue());
                spec.setCategory(specRequest.getCategory());
                productSpecificationRepository.save(spec);
            }
        }

        return mapToDto(product);
    }

    @Transactional
    public ProductDto updateProduct(Long id, CreateProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setOriginalPrice(request.getOriginalPrice());
        product.setDiscount(request.getDiscount());
        product.setStockQuantity(request.getStockQuantity());
        product.setIsActive(request.getIsActive() != null ? request.getIsActive() : true);

        // Update Brand
        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        product.setBrand(brand);

        // Update Category
        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        } else {
            product.setCategory(null);
        }

        // Save product
        product = productRepository.save(product);

        // Delete existing variants and specs
        // First, delete cart items that reference these variants
        List<ProductVariant> existingVariants = productVariantRepository.findByProductId(id);
        for (ProductVariant variant : existingVariants) {
            cartRepository.deleteByVariantId(variant.getId());
        }
        // Then delete variants
        productVariantRepository.findByProductId(id).forEach(productVariantRepository::delete);
        productSpecificationRepository.deleteByProductId(id);

        // Save new variants
        if (request.getVariants() != null && !request.getVariants().isEmpty()) {
            int variantIndex = 1;
            for (ProductVariantRequest variantRequest : request.getVariants()) {
                ProductVariant variant = new ProductVariant();
                variant.setProduct(product);
                variant.setVariantName(variantRequest.getVariantName());
                variant.setColor(variantRequest.getColor());
                variant.setRam(variantRequest.getRam());
                variant.setStorage(variantRequest.getStorage());
                
                // Generate SKU if not provided
                String sku = variantRequest.getSku();
                if (sku == null || sku.trim().isEmpty()) {
                    sku = generateUniqueSku(product.getId(), variantIndex);
                } else {
                    // Check if SKU already exists (and not for current product's variants)
                    Optional<ProductVariant> existingVariant = productVariantRepository.findBySku(sku);
                    if (existingVariant.isPresent() && !existingVariant.get().getProduct().getId().equals(product.getId())) {
                        // SKU exists for another product, generate new one
                        sku = generateUniqueSku(product.getId(), variantIndex);
                    }
                }
                variant.setSku(sku);
                
                variant.setPrice(variantRequest.getPrice() != null ? variantRequest.getPrice() : product.getPrice());
                variant.setStockQuantity(variantRequest.getStockQuantity() != null ? variantRequest.getStockQuantity() : 0);
                variant.setIsActive(variantRequest.getIsActive() != null ? variantRequest.getIsActive() : true);
                variant.setImageUrl(variantRequest.getImageUrl());
                productVariantRepository.save(variant);
                variantIndex++;
            }
        }

        // Save new specifications
        if (request.getSpecifications() != null && !request.getSpecifications().isEmpty()) {
            for (ProductSpecRequest specRequest : request.getSpecifications()) {
                ProductSpecification spec = new ProductSpecification();
                spec.setProduct(product);
                spec.setName(specRequest.getName());
                spec.setValue(specRequest.getValue());
                spec.setCategory(specRequest.getCategory());
                productSpecificationRepository.save(spec);
            }
        }

        return mapToDto(product);
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        // Check if product is referenced in other tables
        StringBuilder errorMessage = new StringBuilder("Không thể xóa sản phẩm vì đang được sử dụng trong: ");
        boolean hasReferences = false;
        
        // Check Cart
        long cartCount = cartRepository.countByProductId(id);
        if (cartCount > 0) {
            errorMessage.append("Giỏ hàng (").append(cartCount).append("), ");
            hasReferences = true;
        }
        
        // Check OrderItem
        long orderItemCount = orderItemRepository.countByProductId(id);
        if (orderItemCount > 0) {
            errorMessage.append("Đơn hàng (").append(orderItemCount).append("), ");
            hasReferences = true;
        }
        
        // Check Review
        long reviewCount = reviewRepository.getReviewCountByProductId(id);
        if (reviewCount > 0) {
            errorMessage.append("Đánh giá (").append(reviewCount).append("), ");
            hasReferences = true;
        }
        
        // Check Question
        List<com.lapzone.lapzone.entity.Question> questions = questionRepository.findByProductId(id);
        if (!questions.isEmpty()) {
            errorMessage.append("Câu hỏi (").append(questions.size()).append("), ");
            hasReferences = true;
        }
        
        if (hasReferences) {
            // Remove trailing comma and space
            String message = errorMessage.toString().replaceAll(", $", "");
            throw new RuntimeException(message);
        }
        
        // Delete variants
        // First, delete cart items that reference these variants
        List<ProductVariant> variants = productVariantRepository.findByProductId(id);
        for (ProductVariant variant : variants) {
            cartRepository.deleteByVariantId(variant.getId());
        }
        // Then delete variants
        productVariantRepository.findByProductId(id).forEach(productVariantRepository::delete);
        
        // Delete specifications
        productSpecificationRepository.deleteByProductId(id);
        
        // Delete images
        productImageRepository.findByProductIdOrderByOrderIndexAsc(id).forEach(productImageRepository::delete);
        
        // Delete product
        productRepository.delete(product);
    }

    /**
     * Generate a unique SKU for a product variant
     * Format: PROD-{productId}-V{variantIndex}
     * If SKU already exists, append timestamp to ensure uniqueness
     */
    private String generateUniqueSku(Long productId, int variantIndex) {
        String baseSku = String.format("PROD-%d-V%d", productId, variantIndex);
        
        // Check if SKU already exists
        Optional<ProductVariant> existing = productVariantRepository.findBySku(baseSku);
        if (existing.isPresent()) {
            // SKU exists, append timestamp to make it unique
            long timestamp = System.currentTimeMillis();
            return String.format("PROD-%d-V%d-%d", productId, variantIndex, timestamp);
        }
        
        return baseSku;
    }
}


