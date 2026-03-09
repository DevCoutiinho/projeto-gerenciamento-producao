package com.marcoscoutinho.gerenciadorproducao.composition.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CompositionDTO(
        @NotNull(message = "O ID da matéria-prima é obrigatório")
        Long rawMaterialId,

        @NotNull(message = "A quantidade é obrigatória")
        @DecimalMin(message = "A quantidade deve ser maior que zero", value = "0.01")
        BigDecimal quantity
) {
}
