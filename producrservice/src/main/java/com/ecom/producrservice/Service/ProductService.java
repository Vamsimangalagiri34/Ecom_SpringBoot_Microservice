package com.ecom.producrservice.Service;

import com.ecom.producrservice.DTOs.ProductRequestDto;
import com.ecom.producrservice.DTOs.ProductResponseDto;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto requestDto);
    ProductResponseDto getProductById(UUID productId);
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto updateProduct(UUID productId, ProductRequestDto requestDto);
    void deleteProduct(UUID productId);
}
