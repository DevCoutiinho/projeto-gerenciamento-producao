package com.marcoscoutinho.gerenciadorproducao.product.dto;

import com.marcoscoutinho.gerenciadorproducao.composition.dto.CompositionDTO;
import com.marcoscoutinho.gerenciadorproducao.composition.dto.CompositionResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponseDTO(
        Long id,
        String code,
        String name,
        BigDecimal amount,
        List<CompositionResponseDTO> compositionList
) {
}
