package com.example.invoice.util;

import org.springframework.stereotype.Component;

import java.time.Year;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InvoiceNumberGenerator {

private final AtomicLong counter = new AtomicLong(1);

public String generateInvoiceNumber() {
int year = Year.now().getValue();
long number = counter.getAndIncrement();

return "INV-" + year + "-" + String.format("%05d", number);
}
}