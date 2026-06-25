package com.quanta.mrp.infrastructure.adapter.out.api;

import com.quanta.mrp.domain.exception.ExternalServiceException;
import com.quanta.mrp.domain.model.Operator;
import com.quanta.mrp.domain.port.out.OperatorExternalPort;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

@Component
public class OperatorWebClientAdapter implements OperatorExternalPort {

    private final WebClient operatorWebClient;

    public OperatorWebClientAdapter(WebClient operatorWebClient) {
        this.operatorWebClient = operatorWebClient;
    }

    @Override
    public Flux<Operator> fetchOperators() {
        return operatorWebClient.get()
                .uri("/users")
                .retrieve()
                .bodyToFlux(OperatorExternalDto.class)
                .map(dto -> new Operator(dto.id(), dto.name(), dto.email(), dto.phone()))
                .timeout(Duration.ofSeconds(5))
                .onErrorResume(WebClientResponseException.class, ex ->
                        Flux.error(new ExternalServiceException("Error en API externa: " + ex.getStatusCode())))
                .onErrorMap(TimeoutException.class, ex ->
                        new ExternalServiceException("Timeout consumiendo API externa"));
    }
}
