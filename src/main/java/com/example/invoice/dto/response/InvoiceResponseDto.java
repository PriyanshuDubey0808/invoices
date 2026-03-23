package com.example.invoice.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceResponseDto {

private Long invoiceId;

private Long customerId;
private String customerName;

private LocalDateTime invoiceDate;

private List<InvoiceItemResponseDto> items;

private BigDecimal totalGst;
private BigDecimal totalAmount;
}