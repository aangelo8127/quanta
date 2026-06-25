package com.quanta.mrp.domain.port.out;

import com.quanta.mrp.domain.model.BomItem;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BomRepositoryPort {
    Mono<BomItem> save(BomItem bomItem);
    Flux<BomItem> findByProductId(Long productId);
}
