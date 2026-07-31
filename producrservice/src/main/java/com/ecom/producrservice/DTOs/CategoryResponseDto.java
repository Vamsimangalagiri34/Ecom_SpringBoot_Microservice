package com.ecom.producrservice.DTOs;

import lombok.Data;

import java.util.UUID;

@Data
public class CategoryResponseDto {
    private UUID categoryId;
    private String name;
    private String description;
}
