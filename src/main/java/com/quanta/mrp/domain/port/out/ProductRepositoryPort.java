package com.quanta.mrp.domain.port.out;

import com.quanta.mrp.domain.model.Product;
import reactor.core.publisher.Mono;

public interface ProductRepositoryPort {
    Mono<Product> save(Product product);
    Mono<Product> findById(Long id);
}
