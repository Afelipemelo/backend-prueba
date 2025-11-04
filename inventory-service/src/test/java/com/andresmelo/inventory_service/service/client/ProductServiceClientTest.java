package com.andresmelo.inventory_service.service.client;

import com.andresmelo.inventory_service.dto.JsonApiResource;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceClientTest {

    @Mock
    private WebClient webClient;

    @Mock
    private WebClient.RequestHeadersUriSpec requestHeadersUriSpec;

    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;
    @Mock
    private WebClient.ResponseSpec responseSpec;

    private ProductServiceClient client;

    private final Integer TIMEOUT_MS = 1000;

    private JsonApiResource mockResource;

    @BeforeEach
    void setUp() {
        client = new ProductServiceClient(webClient, TIMEOUT_MS);
        mockResource = new JsonApiResource();
    }

    private void mockWebClientFlow(HttpStatus status, JsonApiResource body) {
        when(webClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(anyString(), any(Object.class))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.onStatus(any(), any())).thenReturn(responseSpec);

        if (status.is2xxSuccessful()) {
            when(responseSpec.bodyToMono(JsonApiResource.class)).thenReturn(Mono.just(body));
        }
    }

    @Test
    @DisplayName("ÉXITO: Debe devolver JsonApiResource si el servicio responde 200 OK")
    void getProductById_ShouldReturnResource_WhenServiceIs200() {
        mockWebClientFlow(HttpStatus.OK, mockResource);
        JsonApiResource result = client.getProductById(1L);
        assertNotNull(result);
        verify(webClient, times(1)).get();
    }

}