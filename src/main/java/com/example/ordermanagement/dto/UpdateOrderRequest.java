package com.example.ordermanagement.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record UpdateOrderRequest(
    @NotBlank @Size(max = 100) String customerName,
    @NotBlank @Size(max = 150) String productName,
    @NotNull @DecimalMin(value = "0.01") BigDecimal amount
) { }
