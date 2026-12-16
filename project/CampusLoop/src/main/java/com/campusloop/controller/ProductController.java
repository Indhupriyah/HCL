
package com.campusloop.controller;

import com.campusloop.dto.ProductRequest;
import com.campusloop.dto.ProductResponse;
import com.campusloop.enums.ProductCondition;
import com.campusloop.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create product

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request,
            Authentication authentication) {

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(productService.createProduct(
                request, authentication.getName()
            ));
    }

    // View, search and filter products

    @GetMapping
    public List<ProductResponse> getProducts(

            @RequestParam(required = false)
            String search,

            @RequestParam(required = false)
            Long categoryId,

            @RequestParam(required = false)
            ProductCondition condition,

            @RequestParam(required = false)
            BigDecimal minPrice,

            @RequestParam(required = false)
            BigDecimal maxPrice,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size) {

        return productService.getProducts(
            search,
            categoryId,
            condition,
            minPrice,
            maxPrice,
            page,
            size
        );
    }

    // View my listings

    @GetMapping("/my")
    public List<ProductResponse> getMyProducts(
            Authentication authentication) {

        return productService.getMyProducts(
            authentication.getName()
        );
    }

    // View single product

    @GetMapping("/{id}")
    public ProductResponse getProduct(
            @PathVariable Long id) {

        return productService.getProduct(id);
    }

    // Edit product

    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request,
            Authentication authentication) {

        return productService.updateProduct(
            id, request, authentication.getName()
        );
    }

    // Remove product

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id,
            Authentication authentication) {

        productService.deleteProduct(
            id, authentication.getName()
        );

        return ResponseEntity.noContent().build();
    }

    // Upload image

    @PostMapping(
        value = "/{id}/image",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ProductResponse uploadImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file,
            Authentication authentication) {

        return productService.uploadProductImage(
            id, file, authentication.getName()
        );
    }
}
