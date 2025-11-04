package com.andresmelo.products_service.dto;

import com.andresmelo.products_service.entity.Product;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class ProductMapper {

    private static final String IMAGE_DELIMITER = ",";
    private static final String RESOURCE_TYPE = "products";

    public Product toEntity(ProductRequestDTO dto) {
        if (dto == null) return null;
        Product product = new Product();

        product.setProductName(dto.getProductName());
        product.setProductDescription(dto.getProductDescription());
        product.setProductPrice(dto.getProductPrice());
        product.setProductCategory(dto.getProductCategory());
        product.setProductImages(imagesListToString(dto.getProductImages()));

        return product;
    }

    public ProductResponseDTO toResponseDTO(Product entity) {
        if (entity == null) return null;

        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setProductId(entity.getProductId());
        dto.setProductName(entity.getProductName());
        dto.setProductDescription(entity.getProductDescription());
        dto.setProductPrice(entity.getProductPrice());
        dto.setProductCategory(entity.getProductCategory());
        dto.setProductImages(imagesStringToList(entity.getProductImages()));

        return dto;
    }

    public JsonApiResource<ProductResponseDTO> toResource(ProductResponseDTO dto) {
        if (dto == null) return null;
        JsonApiResource.DataAttributes<ProductResponseDTO> dataAttributes = JsonApiResource.DataAttributes.<ProductResponseDTO>builder()
                .id(dto.getProductId())
                .type(RESOURCE_TYPE)
                .attributes(dto)
                .build();

        return JsonApiResource.<ProductResponseDTO>builder()
                .data(dataAttributes)
                .build();
    }

    @SuppressWarnings("unchecked")
    public JsonApiResource<?> toCollectionResource(List<ProductResponseDTO> content, int page, int size, long totalElements, int totalPages) {

        List<JsonApiResource.DataAttributes<ProductResponseDTO>> dataList = content.stream()
                .map(dto -> JsonApiResource.DataAttributes.<ProductResponseDTO>builder()
                        .id(dto.getProductId())
                        .type(RESOURCE_TYPE)
                        .attributes(dto)
                        .build())
                .toList();

        Map<String, Object> metaData = new HashMap<>();
        metaData.put("page", page);
        metaData.put("size", size);
        metaData.put("total_elements", totalElements);
        metaData.put("total_pages", totalPages);

        return JsonApiResource.builder()
                .data(dataList)
                .meta(metaData)
                .build();
    }

    public String imagesListToString(List<String> images) {
        if (images == null || images.isEmpty()) return "";
        return String.join(IMAGE_DELIMITER, images);
    }

    public List<String> imagesStringToList(String images) {
        if (images == null || images.isEmpty()) return Collections.emptyList();
        return Arrays.asList(images.split(IMAGE_DELIMITER));
    }

}