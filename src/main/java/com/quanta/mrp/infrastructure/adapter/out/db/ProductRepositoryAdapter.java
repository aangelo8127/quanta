package com.quanta.mrp.infrastructure.adapter.out.db;

import com.quanta.mrp.domain.model.Product;
import com.quanta.mrp.domain.port.out.ProductRepositoryPort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductR2dbcRepository repository;

    public ProductRepositoryAdapter(ProductR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Product> save(Product product) {
        ProductEntity entity = new ProductEntity(product.id(), product.name());
        return repository.save(entity)
                .map(saved -> new Product(saved.id(), saved.name()));
    }

    @Override
    public Mono<Product> findById(Long id) {
        return repository.findById(id)
                .map(entity -> new Product(entity.id(), entity.name()));
    }
}
