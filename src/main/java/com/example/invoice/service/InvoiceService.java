package com.example.invoice.service;

import com.example.invoice.dto.request.InvoiceRequestDto;
import com.example.invoice.dto.response.InvoiceResponseDto;

import java.util.List;

public interface InvoiceService {

InvoiceResponseDto createInvoice(InvoiceRequestDto request);

InvoiceResponseDto getInvoiceById(Long id);

List<InvoiceResponseDto> getAllInvoices();

String generateInvoicePdf(Long invoiceId);
}