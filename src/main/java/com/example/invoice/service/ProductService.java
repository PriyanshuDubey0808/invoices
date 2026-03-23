package com.example.invoice.service;

import com.example.invoice.dto.request.ProductRequestDto;
import com.example.invoice.dto.response.ProductResponseDto;

import java.util.List;

public interface ProductService {

ProductResponseDto createProduct(ProductRequestDto request);

ProductResponseDto getProductById(Long id);

List<ProductResponseDto> getAllProducts();

ProductResponseDto updateProduct(Long id, ProductRequestDto request);

void deleteProduct(Long id);
}