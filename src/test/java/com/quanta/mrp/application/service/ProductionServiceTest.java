package com.quanta.mrp.application.service;

import com.quanta.mrp.domain.model.BomItem;
import com.quanta.mrp.domain.model.Product;
import com.quanta.mrp.domain.port.out.BomRepositoryPort;
import com.quanta.mrp.domain.port.out.ProductRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductionServiceTest {

    @Mock
    private ProductRepositoryPort productPort;

    @Mock
    private BomRepositoryPort bomPort;

    @InjectMocks
    private ProductionService productionService;

    @Test
    void shouldCalculateMaterialsCorrectly() {
        Product mockProduct = new Product(1L, "Zapato");
        BomItem mockItem1 = new BomItem(1L, 1L, "Cuero", 2);
        BomItem mockItem2 = new BomItem(2L, 1L, "Suela", 1);

        when(productPort.findById(1L)).thenReturn(Mono.just(mockProduct));
        when(bomPort.findByProductId(1L)).thenReturn(Flux.just(mockItem1, mockItem2));

        var result = productionService.calculateMaterials(1L, 100);

        StepVerifier.create(result)
                .expectNextMatches(response ->
                        response.product().equals("Zapato") &&
                        response.quantity() == 100 &&
                        response.materials().size() == 2 &&
                        response.materials().get(0).required() == 200 &&
                        response.materials().get(1).required() == 100
                )
                .verifyComplete();
    }
}
