package com.ecom.producrservice.Service;

import com.ecom.producrservice.DTOs.ProductRequestDto;
import com.ecom.producrservice.DTOs.ProductResponseDto;
import com.ecom.producrservice.Enity.Category;
import com.ecom.producrservice.Enity.Product;
import com.ecom.producrservice.Exception.ResourceNotFoundException;
import com.ecom.producrservice.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        Product product = new Product();
        product.setName(requestDto.getName());
        product.setDescription(requestDto.getDescription());
        product.setPrice(requestDto.getPrice());
        product.setStockQuantity(requestDto.getStockQuantity());
        product.setBrand(requestDto.getBrand());
        product.setImageUrl(requestDto.getImageUrl());
        product.setIsActive(requestDto.getIsActive());
        product.setRating(requestDto.getRating());
        product.setReviewCount(requestDto.getReviewCount());

        if (requestDto.getCategoryId() != null) {
            Category category = new Category();
            category.setCategoryId(requestDto.getCategoryId());
            product.setCategory(category);
        }

        Product savedProduct = productRepository.save(product);
        return mapToResponseDto(savedProduct);
    }

    @Override
    public ProductResponseDto getProductById(UUID productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));
        return mapToResponseDto(product);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto updateProduct(UUID productId, ProductRequestDto requestDto) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        product.setName(requestDto.getName());
        product.setDescription(requestDto.getDescription());
        product.setPrice(requestDto.getPrice());
        product.setStockQuantity(requestDto.getStockQuantity());
        product.setBrand(requestDto.getBrand());
        product.setImageUrl(requestDto.getImageUrl());
        product.setIsActive(requestDto.getIsActive());
        product.setRating(requestDto.getRating());
        product.setReviewCount(requestDto.getReviewCount());

        if (requestDto.getCategoryId() != null) {
            Category category = new Category();
            category.setCategoryId(requestDto.getCategoryId());
            product.setCategory(category);
        }

        Product updatedProduct = productRepository.save(product);
        return mapToResponseDto(updatedProduct);
    }

    @Override
    public void deleteProduct(UUID productId) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found with id: " + productId);
        }
        productRepository.deleteById(productId);
    }

    private ProductResponseDto mapToResponseDto(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(product.getProductId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setBrand(product.getBrand());
        dto.setImageUrl(product.getImageUrl());
        dto.setIsActive(product.getIsActive());
        dto.setRating(product.getRating());
        dto.setReviewCount(product.getReviewCount());
        dto.setCategoryName(product.getCategory() != null ? product.getCategory().getName() : null);
        return dto;
    }
}
