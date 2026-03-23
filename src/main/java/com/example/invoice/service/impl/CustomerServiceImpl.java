package com.example.invoice.service.impl;

import com.example.invoice.dto.request.CustomerRequestDto;
import com.example.invoice.dto.response.CustomerResponseDto;
import com.example.invoice.entity.Customer;
import com.example.invoice.exception.ResourceNotFoundException;
import com.example.invoice.mapper.CustomerMapper;
import com.example.invoice.repository.CustomerRepository;
import com.example.invoice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

private final CustomerRepository customerRepository;
private final CustomerMapper customerMapper;


    @Override
    public CustomerResponseDto createCustomer(CustomerRequestDto request) {
        Customer customer = customerMapper.toEntity(request);
        Customer saved = customerRepository.save(customer);
        return customerMapper.toDto(saved);
    }

    @Cacheable(value = "customers", key = "#id")
    @Override
    public CustomerResponseDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return mapToResponse(customer);
    }

    @Override
    public List<CustomerResponseDto> getAllCustomers() {
        return customerRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public CustomerResponseDto updateCustomer(Long id, CustomerRequestDto request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());

        return mapToResponse(customerRepository.save(customer));
    }

    @CacheEvict(value = "customers", key = "#id")
    @Override
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found");
        }
        customerRepository.deleteById(id);
    }

    private CustomerResponseDto mapToResponse(Customer customer) {
        return CustomerResponseDto.builder().id(customer.getId()).name(customer.getName()).email(customer.getEmail()).phone(customer.getPhone()).address(customer.getAddress()).build();
    }
}