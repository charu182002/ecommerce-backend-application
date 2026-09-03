//package com.ecommerce.ecart.service;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import java.util.Optional;
//
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import com.ecommerce.ecart.entity.Product;
//import com.ecommerce.ecart.repository.ProductRepository;
//import com.ecommerce.ecart.repository.ProductReviewRepository;
//
//@ExtendWith(MockitoExtension.class)
//class ProductServiceTest {
//
//    @Mock
//    private ProductRepository productRepository;
//
//    @Mock
//    private ProductReviewRepository productReviewRepository;
//
//    @InjectMocks
//    private ProductService productService;
//    
//    @Test
//    void shouldReturnProductWhenProductExists() {
//
//        // Arrange
//        Product product = new Product();
//        product.setId(1L);
//        product.setName("Laptop");
//
//        when(productRepository.findById(1L))
//                .thenReturn(Optional.of(product));
//
//        // Act
//        Product result = productService.getProductById(1L);
//
//        // Assert
//        assertNotNull(result);
//        assertEquals("Laptop", result.getName());
//
//        verify(productRepository, times(1)).findById(1L);
//    }
//    
//    @Test
//    void shouldThrowExceptionWhenProductNotFound() {
//
//        // Arrange
//        when(productRepository.findById(1L))
//                .thenReturn(Optional.empty());
//
//        // Act & Assert
//        RuntimeException exception = assertThrows(
//                RuntimeException.class,
//                () -> productService.getProductById(1L));
//
//        assertEquals("Product not found with id 1", exception.getMessage());
//
//        verify(productRepository, times(1)).findById(1L);
//    }
//}


package com.ecommerce.ecart.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import com.ecommerce.ecart.dto.ProductReviewDto;
import com.ecommerce.ecart.entity.Product;
import com.ecommerce.ecart.entity.ProductReview;
import com.ecommerce.ecart.exception.ResourceNotFoundException;
import com.ecommerce.ecart.repository.ProductRepository;
import com.ecommerce.ecart.repository.ProductReviewRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductReviewRepository productReviewRepository;

    @InjectMocks
    private ProductService productService;


    // =========================================================
    // getProductById()
    // =========================================================

    @Test
    void shouldReturnProductWhenProductExists() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = productService.getProductById(1L);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());

        verify(productRepository, times(1)).findById(1L);
    }


    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.getProductById(1L));

        assertEquals(
                "Product not found with id 1",
                exception.getMessage());

        verify(productRepository, times(1)).findById(1L);
    }


    // =========================================================
    // addProduct()
    // =========================================================

    @Test
    void shouldAddProductSuccessfully() {

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(50000.0);

        when(productRepository.save(product))
                .thenReturn(product);

        Product result = productService.addProduct(product);

        assertNotNull(result);
        assertEquals("Laptop", result.getName());
        assertEquals(50000.0, result.getPrice());

        verify(productRepository, times(1)).save(product);
    }


    @Test
    void shouldReturnSavedProductAfterAdding() {

        Product product = new Product();
        product.setId(10L);
        product.setName("Headphones");

        when(productRepository.save(product))
                .thenReturn(product);

        Product result = productService.addProduct(product);

        assertEquals(10L, result.getId());
        assertEquals("Headphones", result.getName());

        verify(productRepository).save(product);
    }


    // =========================================================
    // deleteProduct()
    // =========================================================

    @Test
    void shouldDeleteProductSuccessfully() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        productService.deleteProduct(1L);

        verify(productRepository, times(1))
                .findById(1L);

        verify(productRepository, times(1))
                .delete(product);
    }


    @Test
    void shouldThrowExceptionWhenDeletingNonExistingProduct() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.deleteProduct(1L));

        assertEquals(
                "Product not found with id 1",
                exception.getMessage());

        verify(productRepository, times(1))
                .findById(1L);

        verify(productRepository, times(0))
                .delete(any(Product.class));
    }


    // =========================================================
    // updateProduct()
    // =========================================================

    @Test
    void shouldUpdateProductSuccessfully() {

        Product existingProduct = new Product();
        existingProduct.setId(1L);
        existingProduct.setName("Old Laptop");
        existingProduct.setPrice(40000.0);

        Product updatedProduct = new Product();
        updatedProduct.setName("New Laptop");
        updatedProduct.setDescription("Updated description");
        updatedProduct.setPrice(60000.0);
        updatedProduct.setCategory("Electronics");
        updatedProduct.setSeller("Sony");
        updatedProduct.setStock(20);
        updatedProduct.setRatings(4.8);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(existingProduct));

        when(productRepository.save(existingProduct))
                .thenReturn(existingProduct);

        Product result =
                productService.updateProduct(1L, updatedProduct);

        assertNotNull(result);
        assertEquals("New Laptop", result.getName());
        assertEquals("Updated description", result.getDescription());
        assertEquals(60000.0, result.getPrice());
        assertEquals("Electronics", result.getCategory());
        assertEquals("Sony", result.getSeller());
        assertEquals(20, result.getStock());
        assertEquals(4.8, result.getRatings());

        verify(productRepository, times(1))
                .findById(1L);

        verify(productRepository, times(1))
                .save(existingProduct);
    }


    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingProduct() {

        Product updatedProduct = new Product();
        updatedProduct.setName("New Laptop");

        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.updateProduct(1L, updatedProduct));

        assertEquals(
                "Product not found with id 1",
                exception.getMessage());

        verify(productRepository, times(1))
                .findById(1L);

        verify(productRepository, times(0))
                .save(any(Product.class));
    }


    // =========================================================
    // addReview()
    // =========================================================

    @Test
    void shouldAddReviewSuccessfully() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");

        ProductReviewDto reviewDto = new ProductReviewDto();
        reviewDto.setProductId(1L);
        reviewDto.setComment("Excellent product");
        reviewDto.setRating(5.0);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        productService.addReview(reviewDto);

        verify(productRepository, times(1))
                .findById(1L);

        verify(productReviewRepository, times(1))
                .save(any(ProductReview.class));
    }


    @Test
    void shouldThrowExceptionWhenAddingReviewForNonExistingProduct() {

        ProductReviewDto reviewDto = new ProductReviewDto();
        reviewDto.setProductId(1L);
        reviewDto.setComment("Good product");
        reviewDto.setRating(4.0);

        when(productRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> productService.addReview(reviewDto));

        assertEquals(
                "Product not found",
                exception.getMessage());

        verify(productRepository, times(1))
                .findById(1L);

        verify(productReviewRepository, times(0))
                .save(any(ProductReview.class));
    }


    // =========================================================
    // getAllProducts()
    // =========================================================

    @Test
    void shouldReturnAllProductsWithPagination() {

        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Laptop");
        product1.setReviews(new ArrayList<>());
        product1.setImages(new ArrayList<>());

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Headphones");
        product2.setReviews(new ArrayList<>());
        product2.setImages(new ArrayList<>());

        List<Product> products =
                List.of(product1, product2);

        Page<Product> productPage =
                new PageImpl<>(
                        products,
                        PageRequest.of(0, 10),
                        2);

        when(productRepository.findAll(any(Pageable.class)))
                .thenReturn(productPage);

        Map<String, Object> result =
                productService.getAllProducts(0, 10);

        assertNotNull(result);
        assertEquals(2L, result.get("totalProducts"));

        List<?> resultProducts =
                (List<?>) result.get("products");

        assertEquals(2, resultProducts.size());

        verify(productRepository, times(1))
                .findAll(any(Pageable.class));
    }


    @Test
    void shouldReturnEmptyProductListWhenNoProductsExist() {

        Page<Product> emptyPage =
                new PageImpl<>(
                        List.of(),
                        PageRequest.of(0, 10),
                        0);

        when(productRepository.findAll(any(Pageable.class)))
                .thenReturn(emptyPage);

        Map<String, Object> result =
                productService.getAllProducts(0, 10);

        assertNotNull(result);
        assertEquals(0L, result.get("totalProducts"));

        List<?> resultProducts =
                (List<?>) result.get("products");

        assertEquals(0, resultProducts.size());

        verify(productRepository, times(1))
                .findAll(any(Pageable.class));
    }


    // =========================================================
    // convertToDto()
    // =========================================================

    @Test
    void shouldConvertProductToDto() {

        Product product = new Product();

        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(50000.0);
        product.setDescription("Gaming laptop");
        product.setCategory("Electronics");
        product.setSeller("Dell");
        product.setStock(10);
        product.setRatings(4.5);
        product.setNumOfReviews(2);

        product.setReviews(new ArrayList<>());
        product.setImages(new ArrayList<>());

        var result =
                productService.convertToDto(product);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals(50000.0, result.getPrice());
        assertEquals("Gaming laptop", result.getDescription());
        assertEquals("Electronics", result.getCategory());
        assertEquals("Dell", result.getSeller());
        assertEquals(10, result.getStock());
        assertEquals(4.5, result.getRatings());
        assertEquals(2, result.getNumOfReviews());
    }


    // =========================================================
    // searchProducts()
    // =========================================================

    @Test
    void shouldReturnProductsWhenSearching() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");

        when(productRepository.findAll(any(Specification.class)))
                .thenReturn(List.of(product));

        List<Product> result =
                productService.searchProducts(
                        "Electronics",
                        10000.0,
                        100000.0,
                        "Laptop",
                        4.0);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());

        verify(productRepository, times(1))
                .findAll(any(Specification.class));
    }


    @Test
    void shouldReturnEmptyListWhenNoProductsMatchSearch() {

        when(productRepository.findAll(any(Specification.class)))
                .thenReturn(List.of());

        List<Product> result =
                productService.searchProducts(
                        "Electronics",
                        10000.0,
                        100000.0,
                        "Laptop",
                        4.0);

        assertNotNull(result);
        assertEquals(0, result.size());

        verify(productRepository, times(1))
                .findAll(any(Specification.class));
    }
}

