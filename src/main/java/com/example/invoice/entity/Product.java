package com.example.invoice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false)
private String name;

@Column(nullable = false)
private BigDecimal price;

// GST percentage (e.g., 18%)
@Column(nullable = false)
private BigDecimal gstPercentage;

// One product → many invoice items
@OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
private List<InvoiceItem> invoiceItems = new ArrayList<>();
}