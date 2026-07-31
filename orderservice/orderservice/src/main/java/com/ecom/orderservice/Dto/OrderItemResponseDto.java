package com.ecom.orderservice.Dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class OrderItemResponseDto {
    private UUID orderItemId;
    private UUID productId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal totalAmount;
}
