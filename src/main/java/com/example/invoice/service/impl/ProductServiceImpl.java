package com.example.invoice.service.impl;

import com.example.invoice.dto.request.ProductRequestDto;
import com.example.invoice.dto.response.ProductResponseDto;
import com.example.invoice.entity.Product;
import com.example.invoice.exception.ResourceNotFoundException;
import com.example.invoice.mapper.ProductMapper;
import com.example.invoice.repository.ProductRepository;
import com.example.invoice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

private final ProductRepository productRepository;
private final ProductMapper productMapper;

    @Override
    public ProductResponseDto createProduct(ProductRequestDto request) {
        Product product = productMapper.toEntity(request);
        Product saved = productRepository.save(product);
        return productMapper.toDto(saved);
    }

    @Cacheable(value = "products", key = "#id")
    @Override
    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return mapToResponse(product);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setGstPercentage(request.getGstPercentage());

        return mapToResponse(productRepository.save(product));
    }

    @CacheEvict(value = "products", key = "#id")
    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        productRepository.deleteById(id);
    }

    private ProductResponseDto mapToResponse(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .gstPercentage(product.getGstPercentage())
                .build();
    }
}