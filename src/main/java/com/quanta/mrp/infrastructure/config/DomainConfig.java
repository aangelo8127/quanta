package com.quanta.mrp.infrastructure.config;

import com.quanta.mrp.application.service.BomService;
import com.quanta.mrp.application.service.OperatorService;
import com.quanta.mrp.application.service.ProductService;
import com.quanta.mrp.application.service.ProductionService;
import com.quanta.mrp.domain.port.out.BomRepositoryPort;
import com.quanta.mrp.domain.port.out.OperatorExternalPort;
import com.quanta.mrp.domain.port.out.ProductRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public ProductService productService(ProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }

    @Bean
    public BomService bomService(BomRepositoryPort bomRepositoryPort, ProductRepositoryPort productRepositoryPort) {
        return new BomService(bomRepositoryPort, productRepositoryPort);
    }

    @Bean
    public ProductionService productionService(ProductRepositoryPort productRepositoryPort, BomRepositoryPort bomRepositoryPort) {
        return new ProductionService(productRepositoryPort, bomRepositoryPort);
    }

    @Bean
    public OperatorService operatorService(OperatorExternalPort operatorExternalPort) {
        return new OperatorService(operatorExternalPort);
    }
}
