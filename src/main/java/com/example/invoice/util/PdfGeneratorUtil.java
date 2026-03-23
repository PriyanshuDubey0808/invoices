package com.example.invoice.util;

import com.example.invoice.entity.Invoice;
import com.example.invoice.entity.InvoiceItem;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.math.BigDecimal;

@Component
public class PdfGeneratorUtil {

    @Value("${file.upload-dir}")
    private String uploadDir;

    public String generateInvoicePdf(Invoice invoice) {

        try {
// =========================
// FILE PATH
// =========================
            String fileName = "invoice_" + invoice.getInvoiceNumber() + ".pdf";
            String filePath = uploadDir + File.separator + fileName;

            PdfWriter writer = new PdfWriter(filePath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

// =========================
// 1. COMPANY HEADER
// =========================
            Paragraph companyHeader = new Paragraph("Prish Pvt Ltd")
                    .setBold()
                    .setFontSize(20)
                    .setTextAlignment(TextAlignment.CENTER);

            document.add(companyHeader);

            document.add(new Paragraph("------------------------------------------------------"));

// =========================
// 2. INVOICE DETAILS
// =========================
            document.add(new Paragraph("Invoice No: " + invoice.getInvoiceNumber()));
            document.add(new Paragraph("Date: " + invoice.getInvoiceDate()));

            document.add(new Paragraph("\n"));

// =========================
// 3. CUSTOMER DETAILS
// =========================
            document.add(new Paragraph("Customer Name: " + invoice.getCustomer().getName()));
            document.add(new Paragraph("Email: " + invoice.getCustomer().getEmail()));

            document.add(new Paragraph("\n"));

// =========================
// 4. ITEMS TABLE
// =========================
            float[] columnWidths = {150F, 50F, 80F, 80F, 80F};
            Table table = new Table(columnWidths);

// Header Row
            table.addHeaderCell(new Cell().add(new Paragraph("Product"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY).setBold());

            table.addHeaderCell(new Cell().add(new Paragraph("Qty"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY).setBold());

            table.addHeaderCell(new Cell().add(new Paragraph("Price"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY).setBold());

            table.addHeaderCell(new Cell().add(new Paragraph("GST"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY).setBold());

            table.addHeaderCell(new Cell().add(new Paragraph("Total"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY).setBold());

// Data Rows
            for (InvoiceItem item : invoice.getItems()) {

                table.addCell(new Cell().add(new Paragraph(item.getProduct().getName())));

                table.addCell(new Cell().add(new Paragraph(item.getQuantity().toString()))
                        .setTextAlignment(TextAlignment.CENTER));

                table.addCell(new Cell().add(new Paragraph(item.getPrice().toString()))
                        .setTextAlignment(TextAlignment.RIGHT));

                table.addCell(new Cell().add(new Paragraph(item.getGstAmount().toString()))
                        .setTextAlignment(TextAlignment.RIGHT));

                table.addCell(new Cell().add(new Paragraph(item.getTotalAmount().toString()))
                        .setTextAlignment(TextAlignment.RIGHT));
            }

            document.add(table);

            document.add(new Paragraph("\n"));

// =========================
// 5. TOTALS
// =========================
            document.add(new Paragraph("Total GST: ₹ " + invoice.getTotalGst())
                    .setBold());

            document.add(new Paragraph("Final Amount: ₹ " + invoice.getTotalAmount())
                    .setBold()
                    .setFontSize(14)
                    .setTextAlignment(TextAlignment.RIGHT));

            document.add(new Paragraph("\nThank you for your business!")
                    .setTextAlignment(TextAlignment.CENTER));

// =========================
// CLOSE DOCUMENT
// =========================
            document.close();

            return filePath;

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 debugging

            throw new RuntimeException("Error generating PDF", e);
        }
    }
}