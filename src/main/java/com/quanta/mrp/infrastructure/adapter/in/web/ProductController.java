package com.quanta.mrp.infrastructure.adapter.in.web;

import com.quanta.mrp.application.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductResponse> createProduct(@RequestBody ProductRequest request) {
        return productService.createProduct(request.name())
                .map(product -> new ProductResponse(product.id(), product.name()));
    }
}

record ProductRequest(String name) {}
record ProductResponse(Long id, String name) {}
