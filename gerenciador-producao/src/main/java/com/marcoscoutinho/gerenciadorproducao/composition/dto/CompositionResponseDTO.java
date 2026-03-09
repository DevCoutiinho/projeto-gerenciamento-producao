package com.marcoscoutinho.gerenciadorproducao.composition.dto;

import java.math.BigDecimal;

public record CompositionResponseDTO(
        Long rawMaterialId,
        String rawMaterialName,
        BigDecimal requiredQuantity
) {
}
