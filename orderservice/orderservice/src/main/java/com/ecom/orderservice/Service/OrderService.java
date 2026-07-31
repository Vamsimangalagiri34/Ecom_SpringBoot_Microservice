package com.ecom.orderservice.Service;

import com.ecom.orderservice.Dto.OrderRequestDto;
import com.ecom.orderservice.Dto.OrderResponseDto;
import com.ecom.orderservice.Entity.Order;
import com.ecom.orderservice.Entity.OrderItem;
import com.ecom.orderservice.Enums.OrderStatus;
import com.ecom.orderservice.Exception.ResourceNotFoundException;
import com.ecom.orderservice.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    public OrderResponseDto createOrder(OrderRequestDto requestDto) {
        Order order = new Order();
        order.setUserId(requestDto.getUserId());
        order.setShippingAddress(requestDto.getShippingAddress());
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> items = requestDto.getItems().stream().map(itemDto -> {
            OrderItem item = new OrderItem();
            item.setProductId(itemDto.getProductId());
            item.setQuantity(itemDto.getQuantity());
            item.setPrice(itemDto.getPrice());
            item.setTotalAmount(itemDto.getPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity())));
            item.setOrder(order);
            return item;
        }).collect(Collectors.toList());

        order.setItems(items);
        Order savedOrder = orderRepository.save(order);
        return orderMapper.toResponse(savedOrder);
    }

    public List<OrderResponseDto> getOrdersByUserId(UUID userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponseDto getOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
                .map(orderMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));
    }

    public OrderResponseDto updateOrderStatus(UUID orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));
        order.setStatus(status);
        return orderMapper.toResponse(orderRepository.save(order));
    }
}
