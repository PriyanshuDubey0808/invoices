package com.example.invoice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_items")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItem {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

// Many items → one invoice
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "invoice_id", nullable = false)
private Invoice invoice;

// Many items → one product
@ManyToOne
@JoinColumn(name = "product_id", nullable = false)
private Product product;

@Column(nullable = false)
private Integer quantity;

// Price per unit (snapshot of product price)
@Column(nullable = false, precision = 15, scale = 2)
private BigDecimal price;

// GST % at time of purchase
@Column(nullable = false, precision = 5, scale = 2)
private BigDecimal gstPercentage;

// Calculated GST amount
@Column(nullable = false, precision = 15, scale = 2)
private BigDecimal gstAmount;

// Total for this item (price * qty + gst)
@Column(nullable = false, precision = 15, scale = 2)
private BigDecimal totalAmount;
}