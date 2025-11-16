package com.lapzone.lapzone.controller;

import com.lapzone.lapzone.dto.ApiResponse;
import com.lapzone.lapzone.entity.Product;
import com.lapzone.lapzone.entity.ProductImage;
import com.lapzone.lapzone.repository.ProductImageRepository;
import com.lapzone.lapzone.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/upload")
@RequiredArgsConstructor
public class FileUploadController {
    
    @Value("${app.upload.dir:uploads}")
    private String uploadDir;
    
    @Value("${app.base-url:http://localhost:8080}")
    private String backendUrl;
    
    private final ProductRepository productRepository;
    private final ProductImageRepository productImageRepository;

    @PostMapping("/avatar")
    public ResponseEntity<ApiResponse<String>> uploadAvatar(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam("file") MultipartFile file
    ) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File is empty"));
            }

            // Validate file type
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File must be an image"));
            }

            // Validate file size (max 5MB)
            if (file.getSize() > 5 * 1024 * 1024) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File size must be less than 5MB"));
            }

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null && originalFilename.contains(".") 
                ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                : ".jpg";
            String filename = "avatar_" + UUID.randomUUID().toString() + extension;

            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir, "avatars");
            Files.createDirectories(uploadPath);

            // Save file
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Return URL
            String fileUrl = backendUrl + "/uploads/avatars/" + filename;
            return ResponseEntity.ok(ApiResponse.success("File uploaded successfully", fileUrl));

        } catch (IOException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to upload file: " + e.getMessage()));
        }
    }

    @PostMapping("/image")
    public ResponseEntity<ApiResponse<String>> uploadImage(
            @RequestParam("file") MultipartFile file
    ) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File is empty"));
            }

            // Validate file type
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File must be an image"));
            }

            // Validate file size (max 10MB)
            if (file.getSize() > 10 * 1024 * 1024) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File size must be less than 10MB"));
            }

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null && originalFilename.contains(".") 
                ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                : ".jpg";
            String filename = "img_" + UUID.randomUUID().toString() + extension;

            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir, "images");
            Files.createDirectories(uploadPath);

            // Save file
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Return URL
            String fileUrl = backendUrl + "/uploads/images/" + filename;
            return ResponseEntity.ok(ApiResponse.success("File uploaded successfully", fileUrl));

        } catch (IOException e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to upload file: " + e.getMessage()));
        }
    }

    @PostMapping("/product-image")
    public ResponseEntity<ApiResponse<String>> uploadProductImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("productId") Long productId,
            @RequestParam(required = false, defaultValue = "0") Integer orderIndex,
            @RequestParam(required = false, defaultValue = "false") Boolean isPrimary
    ) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File is empty"));
            }

            // Validate file type
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File must be an image"));
            }

            // Validate file size (max 10MB)
            if (file.getSize() > 10 * 1024 * 1024) {
                return ResponseEntity.badRequest().body(ApiResponse.error("File size must be less than 10MB"));
            }

            // Check if product exists
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // Generate unique filename
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null && originalFilename.contains(".") 
                ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                : ".jpg";
            String filename = "product_" + productId + "_" + UUID.randomUUID().toString() + extension;

            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir, "products");
            Files.createDirectories(uploadPath);

            // Save file
            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Generate file URL
            String fileUrl = backendUrl + "/uploads/products/" + filename;

            // If this is set as primary, unset other primary images
            if (isPrimary) {
                productImageRepository.findByProductIdOrderByOrderIndexAsc(productId).forEach(img -> {
                    if (img.getIsPrimary()) {
                        img.setIsPrimary(false);
                        productImageRepository.save(img);
                    }
                });
            }

            // Save to database
            ProductImage productImage = new ProductImage();
            productImage.setProduct(product);
            productImage.setUrl(fileUrl);
            productImage.setOrderIndex(orderIndex);
            productImage.setIsPrimary(isPrimary);
            productImageRepository.save(productImage);

            return ResponseEntity.ok(ApiResponse.success("Product image uploaded and saved successfully", fileUrl));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to upload product image: " + e.getMessage()));
        }
    }

    @PostMapping("/product-images")
    public ResponseEntity<ApiResponse<java.util.List<String>>> uploadMultipleProductImages(
            @RequestParam("files") MultipartFile[] files,
            @RequestParam("productId") Long productId
    ) {
        try {
            if (files == null || files.length == 0) {
                return ResponseEntity.badRequest().body(ApiResponse.error("No files provided"));
            }

            // Check if product exists
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            java.util.List<String> uploadedUrls = new java.util.ArrayList<>();

            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir, "products");
            Files.createDirectories(uploadPath);

            for (int i = 0; i < files.length; i++) {
                MultipartFile file = files[i];
                
                if (file.isEmpty()) continue;

                // Validate file type
                String contentType = file.getContentType();
                if (contentType == null || !contentType.startsWith("image/")) {
                    continue;
                }

                // Validate file size (max 10MB)
                if (file.getSize() > 10 * 1024 * 1024) {
                    continue;
                }

                // Generate unique filename
                String originalFilename = file.getOriginalFilename();
                String extension = originalFilename != null && originalFilename.contains(".") 
                    ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                    : ".jpg";
                String filename = "product_" + productId + "_" + UUID.randomUUID().toString() + extension;

                // Save file
                Path filePath = uploadPath.resolve(filename);
                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                // Generate file URL
                String fileUrl = backendUrl + "/uploads/products/" + filename;

                // Save to database
                ProductImage productImage = new ProductImage();
                productImage.setProduct(product);
                productImage.setUrl(fileUrl);
                productImage.setOrderIndex(i);
                productImage.setIsPrimary(i == 0); // First image is primary
                productImageRepository.save(productImage);

                uploadedUrls.add(fileUrl);
            }

            return ResponseEntity.ok(ApiResponse.success("Product images uploaded and saved successfully", uploadedUrls));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to upload product images: " + e.getMessage()));
        }
    }

    @PutMapping("/product-images/{imageId}/primary")
    public ResponseEntity<ApiResponse<String>> setPrimaryImage(@PathVariable Long imageId) {
        try {
            ProductImage image = productImageRepository.findById(imageId)
                    .orElseThrow(() -> new RuntimeException("Image not found"));

            // Unset all primary images for this product
            productImageRepository.findByProductIdOrderByOrderIndexAsc(image.getProduct().getId())
                    .forEach(img -> {
                        if (img.getIsPrimary()) {
                            img.setIsPrimary(false);
                            productImageRepository.save(img);
                        }
                    });

            // Set this image as primary and move to first position
            image.setIsPrimary(true);
            image.setOrderIndex(0);
            productImageRepository.save(image);

            // Update orderIndex for other images
            List<ProductImage> allImages = productImageRepository.findByProductIdOrderByOrderIndexAsc(image.getProduct().getId());
            for (int i = 0; i < allImages.size(); i++) {
                ProductImage img = allImages.get(i);
                if (!img.getId().equals(imageId)) {
                    img.setOrderIndex(i + 1);
                    productImageRepository.save(img);
                }
            }

            return ResponseEntity.ok(ApiResponse.success("Primary image updated successfully", image.getUrl()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to set primary image: " + e.getMessage()));
        }
    }

    @PutMapping("/product-images/set-primary")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> setPrimaryImageByUrl(
            @RequestParam("productId") Long productId,
            @RequestParam("imageUrl") String imageUrl
    ) {
        try {
            // Find image by URL (handle URL encoding and partial matching)
            List<ProductImage> allImages = productImageRepository.findByProductIdOrderByOrderIndexAsc(productId);
            ProductImage targetImage = null;
            
            // Decode URL in case it's encoded
            String decodedUrl = URLDecoder.decode(imageUrl, StandardCharsets.UTF_8);
            
            for (ProductImage img : allImages) {
                // Try exact match first
                if (img.getUrl().equals(imageUrl) || img.getUrl().equals(decodedUrl)) {
                    targetImage = img;
                    break;
                }
                // Try matching by filename (in case of URL differences)
                String imgFilename = img.getUrl().substring(img.getUrl().lastIndexOf("/") + 1);
                String requestFilename = imageUrl.substring(imageUrl.lastIndexOf("/") + 1);
                if (imgFilename.equals(requestFilename) || imgFilename.equals(URLDecoder.decode(requestFilename, StandardCharsets.UTF_8))) {
                    targetImage = img;
                    break;
                }
            }
            
            if (targetImage == null) {
                return ResponseEntity.badRequest().body(ApiResponse.error("Image not found. Available images: " + 
                    allImages.stream().map(ProductImage::getUrl).collect(Collectors.joining(", "))));
            }

            // Unset all primary images for this product
            allImages.forEach(img -> {
                if (img.getIsPrimary()) {
                    img.setIsPrimary(false);
                    productImageRepository.save(img);
                }
            });

            // Set this image as primary and move to first position
            targetImage.setIsPrimary(true);
            targetImage.setOrderIndex(0);
            productImageRepository.save(targetImage);

            // Update orderIndex for other images
            List<ProductImage> updatedImages = productImageRepository.findByProductIdOrderByOrderIndexAsc(productId);
            for (int i = 0; i < updatedImages.size(); i++) {
                ProductImage img = updatedImages.get(i);
                if (!img.getId().equals(targetImage.getId())) {
                    img.setOrderIndex(i + 1);
                    productImageRepository.save(img);
                }
            }

            return ResponseEntity.ok(ApiResponse.success("Primary image updated successfully", targetImage.getUrl()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to set primary image: " + e.getMessage()));
        }
    }

    @PutMapping("/product-images/reorder")
    public ResponseEntity<ApiResponse<String>> reorderImages(@RequestBody java.util.Map<String, Object> request) {
        try {
            Long productId = Long.valueOf(request.get("productId").toString());
            @SuppressWarnings("unchecked")
            java.util.List<java.util.Map<String, Object>> imageOrders = (java.util.List<java.util.Map<String, Object>>) request.get("imageOrders");

            for (java.util.Map<String, Object> order : imageOrders) {
                Long imageId = Long.valueOf(order.get("imageId").toString());
                Integer orderIndex = Integer.valueOf(order.get("orderIndex").toString());
                Boolean isPrimary = Boolean.valueOf(order.get("isPrimary").toString());

                ProductImage image = productImageRepository.findById(imageId)
                        .orElseThrow(() -> new RuntimeException("Image not found: " + imageId));

                image.setOrderIndex(orderIndex);
                image.setIsPrimary(isPrimary);
                productImageRepository.save(image);
            }

            // Ensure only one primary image
            List<ProductImage> allImages = productImageRepository.findByProductIdOrderByOrderIndexAsc(productId);
            boolean foundPrimary = false;
            for (ProductImage img : allImages) {
                if (img.getIsPrimary() && foundPrimary) {
                    img.setIsPrimary(false);
                    productImageRepository.save(img);
                } else if (img.getIsPrimary()) {
                    foundPrimary = true;
                }
            }

            return ResponseEntity.ok(ApiResponse.success("Images reordered successfully", "OK"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to reorder images: " + e.getMessage()));
        }
    }
}

