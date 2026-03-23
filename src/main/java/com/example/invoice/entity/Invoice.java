package com.example.invoice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many invoices → one customer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false)
    private LocalDateTime invoiceDate;

    // Total GST for invoice
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalGst;

    // Final amount (including GST)
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalAmount;

    // One invoice → many items
    @OneToMany(mappedBy = "invoice",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<InvoiceItem> items = new ArrayList<>();

    @Column(unique = true, nullable = false)
    private String invoiceNumber;
}