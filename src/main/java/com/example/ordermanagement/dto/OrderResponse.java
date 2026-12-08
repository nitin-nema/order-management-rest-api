package com.example.ordermanagement.dto;

import com.example.ordermanagement.entity.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(Long id, String customerName, String productName,
                            BigDecimal amount, OrderStatus status, LocalDateTime createdAt) { }
