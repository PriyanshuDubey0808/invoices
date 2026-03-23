package com.example.invoice.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItemResponseDto {

private Long productId;
private String productName;
private Integer quantity;

private BigDecimal price;
private BigDecimal gstPercentage;
private BigDecimal gstAmount;

private BigDecimal totalAmount;
}