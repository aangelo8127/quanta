package com.quanta.mrp.application.service;

import com.quanta.mrp.domain.model.Product;
import com.quanta.mrp.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

public class ProductService {
    private final ProductRepositoryPort productRepositoryPort;

    public ProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    public Mono<Product> createProduct(String name) {
        return productRepositoryPort.save(new Product(null, name));
    }
}
