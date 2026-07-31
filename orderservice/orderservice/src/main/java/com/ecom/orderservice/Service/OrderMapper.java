package com.ecom.orderservice.Service;

import com.ecom.orderservice.Dto.OrderItemResponseDto;
import com.ecom.orderservice.Dto.OrderResponseDto;
import com.ecom.orderservice.Entity.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderResponseDto toResponse(Order order) {
        OrderResponseDto response = new OrderResponseDto();
        response.setOrderId(order.getOrderId());
        response.setUserId(order.getUserId());
        response.setShippingAddress(order.getShippingAddress());
        response.setStatus(order.getStatus());
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedAt(order.getUpdatedAt());

        if (order.getItems() != null) {
            List<OrderItemResponseDto> items = order.getItems().stream().map(this::toItemResponse).collect(Collectors.toList());
            response.setItems(items);
        }

        return response;
    }

    public OrderItemResponseDto toItemResponse(com.ecom.orderservice.Entity.OrderItem item) {
        OrderItemResponseDto dto = new OrderItemResponseDto();
        dto.setOrderItemId(item.getOrderItemId());
        dto.setProductId(item.getProductId());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        dto.setTotalAmount(item.getTotalAmount());
        return dto;
    }
}
