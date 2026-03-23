package com.example.invoice.mapper;

import com.example.invoice.dto.response.InvoiceResponseDto;
import com.example.invoice.entity.Invoice;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {InvoiceItemMapper.class})
public interface InvoiceMapper {

InvoiceResponseDto toDto(Invoice invoice);
}