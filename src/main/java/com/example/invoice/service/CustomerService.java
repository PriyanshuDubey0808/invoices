package com.example.invoice.service;

import com.example.invoice.dto.request.CustomerRequestDto;
import com.example.invoice.dto.response.CustomerResponseDto;

import java.util.List;

public interface CustomerService {

CustomerResponseDto createCustomer(CustomerRequestDto request);

CustomerResponseDto getCustomerById(Long id);

List<CustomerResponseDto> getAllCustomers();

CustomerResponseDto updateCustomer(Long id, CustomerRequestDto request);

void deleteCustomer(Long id);
}