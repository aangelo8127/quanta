package com.quanta.mrp.infrastructure.adapter.out.db;

import com.quanta.mrp.domain.model.BomItem;
import com.quanta.mrp.domain.port.out.BomRepositoryPort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class BomRepositoryAdapter implements BomRepositoryPort {

    private final BomR2dbcRepository repository;

    public BomRepositoryAdapter(BomR2dbcRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<BomItem> save(BomItem bomItem) {
        BomItemEntity entity = new BomItemEntity(bomItem.id(), bomItem.productId(), bomItem.material(), bomItem.quantity());
        return repository.save(entity)
                .map(saved -> new BomItem(saved.id(), saved.productId(), saved.material(), saved.quantity()));
    }

    @Override
    public Flux<BomItem> findByProductId(Long productId) {
        return repository.findByProductId(productId)
                .map(entity -> new BomItem(entity.id(), entity.productId(), entity.material(), entity.quantity()));
    }
}
