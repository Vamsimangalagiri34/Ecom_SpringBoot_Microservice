package com.ecom.producrservice.DTOs;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ProductResponseDto {
    private UUID productId;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private String brand;
    private String categoryName;
    private String imageUrl;
    private Boolean isActive;
    private Integer rating;
    private Integer reviewCount;
}
