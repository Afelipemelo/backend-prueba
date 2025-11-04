package com.andresmelo.products_service.integration;

import com.andresmelo.products_service.dto.ProductRequestDTO;
import com.andresmelo.products_service.dto.ProductRequestWrapper;
import com.andresmelo.products_service.model.ProductCategory;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ProductControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private final String BASE_URL = "/api/v1/products";
    private final String API_KEY_HEADER = "X-API-KEY";
    private final String VALID_API_KEY = "my-secret-key";
    private final String JSON_API_MEDIA_TYPE = "application/vnd.api+json";

    private String validRequestJson;
    private Long existingProductId;

    @BeforeEach
    void setUp() {
        existingProductId = 1L;

        ProductRequestDTO dto = new ProductRequestDTO();
        dto.setProductName("Test Integration Product");
        dto.setProductDescription("Producto para prueba de integración.");
        dto.setProductPrice(99.00);
        dto.setProductCategory(ProductCategory.ELECTRONICS_TECHNOLOGY);

        ProductRequestWrapper.DataAttributes attributes = new ProductRequestWrapper.DataAttributes();
        attributes.setType("products");
        attributes.setAttributes(dto);

        ProductRequestWrapper wrapper = new ProductRequestWrapper();
        wrapper.setData(attributes);

        try {
            validRequestJson = objectMapper.writeValueAsString(wrapper);
        } catch (Exception e) {
            throw new RuntimeException("Error al serializar DTO para la prueba.", e);
        }
    }

    @Test
    @DisplayName("Debe retornar un 201 si lso datos son validos")
    void createProduct_ShouldReturn201_WhenDataIsValid() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(JSON_API_MEDIA_TYPE)
                        .header(API_KEY_HEADER, VALID_API_KEY)
                        .accept(JSON_API_MEDIA_TYPE)
                        .content(validRequestJson))

                .andExpect(status().isCreated())

                .andExpect(content().contentType(JSON_API_MEDIA_TYPE))

                .andExpect(jsonPath("$.data.id").exists())

                .andExpect(jsonPath("$.data.attributes.productName").value("Test Integration Product"));
    }

    @Test
    @DisplayName("Debe retornal 400 si falta algun campo obligaotrio")
    void createProduct_ShouldReturn400_WhenRequiredFieldIsMissing() throws Exception {
        String invalidJson = validRequestJson.replace("\"Test Integration Product\"", "\"\"");

        mockMvc.perform(post(BASE_URL)
                        .contentType(JSON_API_MEDIA_TYPE)
                        .header(API_KEY_HEADER, VALID_API_KEY)
                        .content(invalidJson))

                .andExpect(status().isBadRequest())

                .andExpect(jsonPath("$.errors").isArray())
                .andExpect(jsonPath("$.errors[0].status").value("400"));
    }

    @Test
    @DisplayName("Debe retornal 200 cuando el id existe")
    void getProductById_ShouldReturn200_WhenIdExists() throws Exception {

        mockMvc.perform(get(BASE_URL + "/" + existingProductId)
                        .accept(JSON_API_MEDIA_TYPE))

                .andExpect(status().isOk())

                .andExpect(content().contentType(JSON_API_MEDIA_TYPE))

                .andExpect(jsonPath("$.data.id").value(existingProductId));
    }

    @Test
    @DisplayName("Debe retornar 400 cuando el id no existe")
    void getProductById_ShouldReturn404_WhenIdDoesNotExist() throws Exception {
        long nonExistingId = 99999L;

        mockMvc.perform(get(BASE_URL + "/" + nonExistingId)
                        .accept(JSON_API_MEDIA_TYPE))

                .andExpect(status().isNotFound())

                .andExpect(jsonPath("$.errors[0].code").value("PRODUCT_NOT_FOUND"));
    }

    @Test
    @DisplayName("Debe retornar 401 cuando la api key sea invalida")
    void createProduct_ShouldReturn401_WhenApiKeyIsInvalid() throws Exception {
        mockMvc.perform(post(BASE_URL)
                        .contentType(JSON_API_MEDIA_TYPE)
                        .header(API_KEY_HEADER, "clave_invalida")
                        .content(validRequestJson))

                .andExpect(status().isUnauthorized())

                .andExpect(jsonPath("$.errors[0].title").value("Unauthorized"));
    }
}
