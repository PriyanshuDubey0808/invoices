package com.example.invoice.service.impl;

import com.example.invoice.dto.request.InvoiceRequestDto;
import com.example.invoice.dto.request.InvoiceItemRequestDto;
import com.example.invoice.dto.response.*;
import com.example.invoice.entity.*;
import com.example.invoice.exception.ResourceNotFoundException;
import com.example.invoice.mapper.InvoiceMapper;
import com.example.invoice.repository.*;
import com.example.invoice.service.InvoiceService;
import com.example.invoice.util.InvoiceNumberGenerator;
import com.example.invoice.util.PdfGeneratorUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

private final CustomerRepository customerRepository;
private final ProductRepository productRepository;
private final InvoiceRepository invoiceRepository;
private final PdfGeneratorUtil pdfGeneratorUtil;
private final InvoiceNumberGenerator invoiceNumberGenerator;
private final InvoiceMapper invoiceMapper;

    @Override
    @Transactional
    public InvoiceResponseDto createInvoice(InvoiceRequestDto request) {

// 1. Fetch Customer
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

// 2. Create Invoice
        Invoice invoice = new Invoice();
        invoice.setCustomer(customer);
        invoice.setInvoiceDate(LocalDateTime.now());
        invoice.setInvoiceNumber(invoiceNumberGenerator.generateInvoiceNumber());

        BigDecimal totalGst = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;

        List<InvoiceItem> items = new ArrayList<>();

// ================================
// STEP 3: BULK FETCH PRODUCTS
// ================================
        List<Long> productIds = request.getItems()
                .stream()
                .map(InvoiceItemRequestDto::getProductId)
                .toList();

        List<Product> products = productRepository.findByIdIn(productIds);

        Map<Long, Product> productMap = products.stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

// ================================
//  STEP 4: LOOP THROUGH ITEMS
// ================================
        for (InvoiceItemRequestDto itemReq : request.getItems()) {

//  USE MAP INSTEAD OF DB CALL
            Product product = productMap.get(itemReq.getProductId());

            if (product == null) {
                throw new ResourceNotFoundException(
                        "Product not found: " + itemReq.getProductId());
            }

            BigDecimal price = product.getPrice();
            BigDecimal gstPercent = product.getGstPercentage();
            BigDecimal quantity = BigDecimal.valueOf(itemReq.getQuantity());

            BigDecimal baseAmount = price.multiply(quantity);

            BigDecimal gstAmount = baseAmount.multiply(gstPercent)
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

            BigDecimal itemTotal = baseAmount.add(gstAmount);

            totalGst = totalGst.add(gstAmount);
            totalAmount = totalAmount.add(itemTotal);

            InvoiceItem item = InvoiceItem.builder()
                    .invoice(invoice)
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .price(price)
                    .gstPercentage(gstPercent)
                    .gstAmount(gstAmount)
                    .totalAmount(itemTotal)
                    .build();

            items.add(item);
        }

// 5. Set values
        invoice.setItems(items);
        invoice.setTotalGst(totalGst);
        invoice.setTotalAmount(totalAmount);

// 6. Save
        Invoice saved = invoiceRepository.save(invoice);

        return invoiceMapper.toDto(saved);
    }

    @Cacheable(value = "invoices", key = "#id")
    @Override
    public InvoiceResponseDto getInvoiceById(Long id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));

        return mapToResponse(invoice);
    }

    @Override
    public List<InvoiceResponseDto> getAllInvoices() {
        return invoiceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public String generateInvoicePdf(Long invoiceId) {

        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));

        return pdfGeneratorUtil.generateInvoicePdf(invoice);
    }

// =========================
// MAPPING
// =========================

    private InvoiceResponseDto mapToResponse(Invoice invoice) {

        List<InvoiceItemResponseDto> items = invoice.getItems().stream()
                .map(item -> InvoiceItemResponseDto.builder()
                        .productId(item.getProduct().getId())
                        .productName(item.getProduct().getName())
                        .quantity(item.getQuantity())
                        .price(item.getPrice())
                        .gstPercentage(item.getGstPercentage())
                        .gstAmount(item.getGstAmount())
                        .totalAmount(item.getTotalAmount())
                        .build())
                .collect(Collectors.toList());

        return InvoiceResponseDto.builder()
                .invoiceId(invoice.getId())
                .customerId(invoice.getCustomer().getId())
                .customerName(invoice.getCustomer().getName())
                .invoiceDate(invoice.getInvoiceDate())
                .items(items)
                .totalGst(invoice.getTotalGst())
                .totalAmount(invoice.getTotalAmount())
                .build();
    }
}