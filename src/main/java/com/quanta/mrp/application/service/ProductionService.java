package com.quanta.mrp.application.service;

import com.quanta.mrp.domain.exception.ResourceNotFoundException;
import com.quanta.mrp.domain.model.MaterialRequirement;
import com.quanta.mrp.domain.model.ProductionCalculation;
import com.quanta.mrp.domain.port.out.BomRepositoryPort;
import com.quanta.mrp.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

public class ProductionService {
    private final ProductRepositoryPort productRepositoryPort;
    private final BomRepositoryPort bomRepositoryPort;

    public ProductionService(ProductRepositoryPort productRepositoryPort, BomRepositoryPort bomRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
        this.bomRepositoryPort = bomRepositoryPort;
    }

    public Mono<ProductionCalculation> calculateMaterials(Long productId, Integer quantity) {
        return productRepositoryPort.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Product not found")))
                .flatMap(product -> bomRepositoryPort.findByProductId(productId)
                        .map(bomItem -> new MaterialRequirement(
                                bomItem.material(),
                                bomItem.quantity() * quantity
                        ))
                        .collectList()
                        .map(materials -> new ProductionCalculation(
                                product.name(),
                                quantity,
                                materials
                        ))
                );
    }
}
