package com.example.invoice.mapper;

import com.example.invoice.dto.request.CustomerRequestDto;
import com.example.invoice.dto.response.CustomerResponseDto;
import com.example.invoice.entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    Customer toEntity(CustomerRequestDto dto);

    CustomerResponseDto toDto(Customer entity);
}