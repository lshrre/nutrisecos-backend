package com.nutrisecos.nutrisecosbackend.service.implementation;

import com.nutrisecos.nutrisecosbackend.model.Product;
import com.nutrisecos.nutrisecosbackend.repository.ProductRepository;
import com.nutrisecos.nutrisecosbackend.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl extends GenericServiceImpl<Product, Long> implements IProductService {

    private final ProductRepository productRepository;

    @Override
    protected JpaRepository<Product, Long> getRepo() {
        return productRepository;
    }
}