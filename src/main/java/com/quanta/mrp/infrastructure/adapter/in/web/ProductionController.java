package com.quanta.mrp.infrastructure.adapter.in.web;

import com.quanta.mrp.application.service.ProductionService;
import com.quanta.mrp.domain.model.ProductionCalculation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/production")
public class ProductionController {

    private final ProductionService productionService;

    public ProductionController(ProductionService productionService) {
        this.productionService = productionService;
    }

    @GetMapping("/calculate")
    public Mono<ProductionCalculation> calculateMaterials(
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        return productionService.calculateMaterials(productId, quantity);
    }
}
