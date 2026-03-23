package com.example.invoice.mapper;

import com.example.invoice.dto.request.ProductRequestDto;
import com.example.invoice.dto.response.ProductResponseDto;
import com.example.invoice.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

Product toEntity(ProductRequestDto dto);

ProductResponseDto toDto(Product entity);
}