package com.andresmelo.inventory_service.service.client;

import com.andresmelo.inventory_service.dto.JsonApiResource;
import com.andresmelo.inventory_service.exception.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
public class ProductServiceClient {

    private final WebClient webClient;
    private final Duration timeout;

    @Autowired
    public ProductServiceClient(WebClient productWebClient, Integer productClientTimeout) {
        this.webClient = productWebClient;
        this.timeout = Duration.ofMillis(productClientTimeout);
    }

    public JsonApiResource getProductById(Long productId) {
        try {
            return webClient.get()
                    .uri("/{productId}", productId)
                    .retrieve()
                    .onStatus(status -> status.value() == 404,
                            response -> Mono.error(new ProductNotFoundException("Producto no encontrado en el servicio de productos.")))
                    .bodyToMono(JsonApiResource.class)
                    .block(this.timeout);

        } catch (WebClientResponseException ex) {
            if (ex.getCause() instanceof ProductNotFoundException) {
                throw (ProductNotFoundException) ex.getCause();
            }
            if (ex.getStatusCode().is4xxClientError()) {
                throw new ProductNotFoundException("Error del cliente al consultar el producto: " + ex.getStatusText());
            }
            throw new ProductServiceUnavailableException("El servicio de productos retornó un error 500 o de red.");

        } catch (WebClientRequestException | IllegalStateException ex) {
            throw new ProductServiceUnavailableException("Timeout o error de conexión al consultar el servicio de productos.");
        }
    }
}
