package com.quanta.mrp.infrastructure.adapter.in.web;

import com.quanta.mrp.application.service.BomService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/products/{productId}/materials")
public class BomController {

    private final BomService bomService;

    public BomController(BomService bomService) {
        this.bomService = bomService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<BomItemResponse> addMaterial(@PathVariable Long productId, @RequestBody BomItemRequest request) {
        return bomService.addMaterial(productId, request.material(), request.quantity())
                .map(item -> new BomItemResponse(item.id(), item.productId(), item.material(), item.quantity()));
    }
}

record BomItemRequest(String material, Integer quantity) {}
record BomItemResponse(Long id, Long productId, String material, Integer quantity) {}
