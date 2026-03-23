package com.example.invoice.mapper;

import com.example.invoice.dto.response.InvoiceItemResponseDto;
import com.example.invoice.entity.InvoiceItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InvoiceItemMapper {

@Mapping(expression = "java(item.getProduct().getName())", target = "productName")
InvoiceItemResponseDto toDto(InvoiceItem item);
}