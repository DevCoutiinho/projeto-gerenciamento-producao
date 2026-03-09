package com.marcoscoutinho.gerenciadorproducao.product.mapper;

import com.marcoscoutinho.gerenciadorproducao.composition.mapper.CompositionMapper;
import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductCreateDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.product.model.Product;

public class ProductMapper {

    public static ProductResponseDTO toDTO(Product product){
        return new ProductResponseDTO(
                product.getId(),
                product.getCode(),
                product.getName(),
                product.getAmount(),
                product.getComposition().stream()
                        .map(CompositionMapper::toDTO)
                        .toList()
        );
    }

    public static Product toEntity(ProductCreateDTO dto){
        return new Product(
                dto.code(),
                dto.name(),
                dto.amount()
        );
    }
}
