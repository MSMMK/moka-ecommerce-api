package com.moka.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.moka.ecommerce.entity.Product;
import com.moka.ecommerce.repository.ProductRepository;
import com.moka.ecommerce.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    
    @Override
    public List<Product> getProductList() {
        return productRepository.findAll();
    }

}
