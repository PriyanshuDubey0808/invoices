package com.example.invoice.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {

private Long id;
private String name;
private BigDecimal price;
private BigDecimal gstPercentage;
}