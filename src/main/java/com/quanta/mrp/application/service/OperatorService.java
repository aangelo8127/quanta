package com.quanta.mrp.application.service;

import com.quanta.mrp.domain.model.Operator;
import com.quanta.mrp.domain.port.out.OperatorExternalPort;
import reactor.core.publisher.Flux;

public class OperatorService {
    private final OperatorExternalPort operatorExternalPort;

    public OperatorService(OperatorExternalPort operatorExternalPort) {
        this.operatorExternalPort = operatorExternalPort;
    }

    public Flux<Operator> getAllOperators() {
        return operatorExternalPort.fetchOperators();
    }
}
