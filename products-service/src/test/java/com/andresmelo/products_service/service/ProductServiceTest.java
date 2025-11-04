package com.andresmelo.products_service.service;

import com.andresmelo.products_service.dto.ProductMapper;
import com.andresmelo.products_service.dto.ProductRequestDTO;
import com.andresmelo.products_service.dto.ProductResponseDTO;
import com.andresmelo.products_service.entity.Product;
import com.andresmelo.products_service.exception.ProductAlreadyExistsException;
import com.andresmelo.products_service.exception.ProductNotFoundException;
import com.andresmelo.products_service.model.ProductCategory;
import com.andresmelo.products_service.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product existingProduct;
    private ProductRequestDTO requestDTO;
    private ProductResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        existingProduct = Product.builder()
                .productId(1L)
                .productName("Camisa gamer plus")
                .productPrice(299.99)
                .productCategory(ProductCategory.HOME_DECORATION)
                .build();

        requestDTO = new ProductRequestDTO();
        requestDTO.setProductName("Camisa gamer plus");

        responseDTO = new ProductResponseDTO();
        responseDTO.setProductId(1L);
    }

    @Test
    @DisplayName("Debe retornar DTO cuando el producto exista")
    void findById_ShouldReturnDTO_WhenProductExists() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productMapper.toResponseDTO(existingProduct)).thenReturn(responseDTO);

        ProductResponseDTO result = productService.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getProductId());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el producto no exista")
    void findById_ShouldThrowException_WhenProductDoesNotExist() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));

        assertThrows(ProductNotFoundException.class, () -> productService.findById(1L));
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Debe guardar el producto cuando el nombre sea nuevo")
    void create_ShouldSaveProduct_WhenNameIsNew() {
        when(productRepository.findByProductNameIgnoreCase(anyString())).thenReturn(Optional.empty());
        when(productMapper.toEntity(requestDTO)).thenReturn(existingProduct);
        when(productRepository.save(any(Product.class))).thenReturn(existingProduct);
        when(productMapper.toResponseDTO(any(Product.class))).thenReturn(responseDTO);

        ProductResponseDTO result = productService.create(requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getProductId());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el nombre exista")
    void create_ShouldThrowException_WhenNameAlreadyExists() {
        when(productRepository.findByProductNameIgnoreCase(requestDTO.getProductName()))
                .thenReturn(Optional.of(existingProduct));

        assertThrows(ProductAlreadyExistsException.class, () -> productService.create(requestDTO));
        verify(productRepository, times(1)).findByProductNameIgnoreCase(requestDTO.getProductName());
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    @DisplayName("Debe actualizar y guardar cuando el ID exista")
    void update_ShouldUpdateAndSave_WhenIdExists() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.findByProductNameIgnoreCase(anyString()))
                .thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(existingProduct);
        when(productMapper.toResponseDTO(any(Product.class))).thenReturn(responseDTO);

        ProductResponseDTO result = productService.update(1L, requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getProductId());
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el ID no exista")
    void update_ShouldThrowException_WhenIdDoesNotExist() {
        when(productRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.update(99L, requestDTO));

        verify(productRepository, times(1)).findById(99L);
        verify(productRepository, never()).save(any(Product.class));
    }
}
