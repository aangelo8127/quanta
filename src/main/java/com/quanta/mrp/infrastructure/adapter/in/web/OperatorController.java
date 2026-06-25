package com.quanta.mrp.infrastructure.adapter.in.web;

import com.quanta.mrp.application.service.OperatorService;
import com.quanta.mrp.domain.model.Operator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/operators")
public class OperatorController {

    private final OperatorService operatorService;

    public OperatorController(OperatorService operatorService) {
        this.operatorService = operatorService;
    }

    @GetMapping
    public Flux<Operator> getOperators() {
        return operatorService.getAllOperators();
    }
}
