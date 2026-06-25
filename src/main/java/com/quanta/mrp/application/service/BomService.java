package com.quanta.mrp.application.service;

import com.quanta.mrp.domain.exception.ResourceNotFoundException;
import com.quanta.mrp.domain.model.BomItem;
import com.quanta.mrp.domain.port.out.BomRepositoryPort;
import com.quanta.mrp.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

public class BomService {
    private final BomRepositoryPort bomRepositoryPort;
    private final ProductRepositoryPort productRepositoryPort;

    public BomService(BomRepositoryPort bomRepositoryPort, ProductRepositoryPort productRepositoryPort) {
        this.bomRepositoryPort = bomRepositoryPort;
        this.productRepositoryPort = productRepositoryPort;
    }

    public Mono<BomItem> addMaterial(Long productId, String material, Integer quantity) {
        return productRepositoryPort.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product not found")))
                .flatMap(product -> bomRepositoryPort.save(new BomItem(null, product.id(), material, quantity)));
    }
}
