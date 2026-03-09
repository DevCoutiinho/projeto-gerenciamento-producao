package com.marcoscoutinho.gerenciadorproducao.product.dto;

import com.marcoscoutinho.gerenciadorproducao.composition.dto.CompositionDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record ProductUpdateDTO(
        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotNull(message = "O valor é obrigatório")
        @DecimalMin(message = "o valor deve ser maior que zero", value = "0.01")
        BigDecimal amount,

        @NotEmpty(message = "A lista de composições não pode ser vazia")
        @Valid
        List<CompositionDTO> composition

) {
}
