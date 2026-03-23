package com.example.invoice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDto {

@NotBlank(message = "Product name is required")
private String name;

@NotNull(message = "Price is required")
private BigDecimal price;

@NotNull(message = "GST percentage is required")
private BigDecimal gstPercentage;
}