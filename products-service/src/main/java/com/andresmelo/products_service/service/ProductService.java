package com.andresmelo.products_service.service;

import com.andresmelo.products_service.dto.ProductRequestDTO;
import com.andresmelo.products_service.dto.ProductResponseDTO;
import org.springframework.data.domain.*;
import java.util.Map;

public interface ProductService {

    Page<ProductResponseDTO> list(Pageable pageable);
    ProductResponseDTO findById(Long id);
    ProductResponseDTO create(ProductRequestDTO dto);
    ProductResponseDTO update(Long id, ProductRequestDTO dto);
    Map<String, String> delete(Long id);
}
