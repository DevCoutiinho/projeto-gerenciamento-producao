package com.marcoscoutinho.gerenciadorproducao.composition.mapper;

import com.marcoscoutinho.gerenciadorproducao.composition.dto.CompositionResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;

public class CompositionMapper {

    public static  CompositionResponseDTO toDTO(ProductComposition productComposition){
        return new CompositionResponseDTO(
                productComposition.getRawMaterial().getId(),
                productComposition.getRawMaterial().getName(),
                productComposition.getRequiredQuantity()

        );
    }
}
