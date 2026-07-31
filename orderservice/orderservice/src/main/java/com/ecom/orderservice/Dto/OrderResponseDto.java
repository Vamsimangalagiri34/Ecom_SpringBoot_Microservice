package com.ecom.orderservice.Dto;

import com.ecom.orderservice.Enums.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
public class OrderResponseDto {
    private UUID orderId;
    private UUID userId;
    private String shippingAddress;
    private OrderStatus status;
    private List<OrderItemResponseDto> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
