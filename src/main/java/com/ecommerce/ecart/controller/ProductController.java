package com.ecommerce.ecart.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.ecart.entity.Product;
import com.ecommerce.ecart.service.ProductService;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import com.ecommerce.ecart.S3Service;

import software.amazon.awssdk.services.s3.model.S3Exception;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @Autowired
    private S3Service s3Service;

    // Get all products (Pagination)
    @GetMapping
    public Map<String, Object> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return productService.getAllProducts(page, size);
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Search products
    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double rating) {

        return productService.searchProducts(
                category, minPrice, maxPrice, keyword, rating);
    }

    // Add Product (ADMIN only)
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    // Update Product (ADMIN only)
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // Delete Product (ADMIN only)
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully.";
    }
    
 // Get product image from private S3 bucket
    @GetMapping("/images/{filename}")
    public ResponseEntity<byte[]> getProductImage(
            @PathVariable String filename) {

        if (!filename.matches("[0-9]+\\.jpg")) {
            return ResponseEntity.badRequest().build();
        }

        try {
            String key = "products/" + filename;

            byte[] image = s3Service.downloadImage(key);

            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(image);

        } catch (S3Exception e) {
            if (e.statusCode() == 404) {
                return ResponseEntity.notFound().build();
            }
            throw e;
        }
    }
}

























