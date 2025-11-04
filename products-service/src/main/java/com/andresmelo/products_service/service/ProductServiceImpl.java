package com.andresmelo.products_service.service;

import com.andresmelo.products_service.dto.*;
import com.andresmelo.products_service.entity.Product;
import com.andresmelo.products_service.exception.ProductAlreadyExistsException;
import com.andresmelo.products_service.exception.ProductNotFoundException;
import com.andresmelo.products_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepo;
    private final ProductMapper productMapper;

    @Override
    public Page<ProductResponseDTO> list(Pageable pageable) {
        return productRepo.findAll(pageable).map(productMapper::toResponseDTO);
    }

    @Override
    public ProductResponseDTO findById(Long id) {
        return productRepo.findById(id)
                .map(productMapper::toResponseDTO)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    @Transactional
    public ProductResponseDTO create(ProductRequestDTO producDTO) {
        productRepo.findByProductNameIgnoreCase(producDTO.getProductName())
                .ifPresent(existingProduct -> {
                    throw new ProductAlreadyExistsException(producDTO.getProductName());
                });
        Product product = productMapper.toEntity(producDTO);

        return productMapper.toResponseDTO(productRepo.save(product));
    }

    @Override
    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO producDTO) {
        Product productToUpdate = productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        String newProductName = producDTO.getProductName();

        productRepo.findByProductNameIgnoreCase(newProductName)
                .ifPresent(existingProduct -> {
                    if (!existingProduct.getProductId().equals(id)) {
                        throw new ProductAlreadyExistsException(newProductName);
                    }
                });

        productToUpdate.setProductName(newProductName);
        productToUpdate.setProductDescription(producDTO.getProductDescription());
        productToUpdate.setProductPrice(producDTO.getProductPrice());
        productToUpdate.setProductCategory(producDTO.getProductCategory());

        productToUpdate.setProductImages(productMapper.imagesListToString(producDTO.getProductImages()));

        return productMapper.toResponseDTO(productRepo.save(productToUpdate));
    }

    @Override
    public Map<String, String> delete(Long id) {
        productRepo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        productRepo.deleteById(id);

        return Map.of("message", "El producto con ID " + id + " ha sido eliminado exitosamente.");
    }
}