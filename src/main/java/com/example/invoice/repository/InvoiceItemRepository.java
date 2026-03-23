package com.example.invoice.repository;

import com.example.invoice.entity.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {

List<InvoiceItem> findByInvoiceId(Long invoiceId);
}