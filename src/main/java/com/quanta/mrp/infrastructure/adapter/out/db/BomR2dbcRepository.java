package com.quanta.mrp.infrastructure.adapter.out.db;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface BomR2dbcRepository extends ReactiveCrudRepository<BomItemEntity, Long> {
    Flux<BomItemEntity> findByProductId(Long productId);
}
