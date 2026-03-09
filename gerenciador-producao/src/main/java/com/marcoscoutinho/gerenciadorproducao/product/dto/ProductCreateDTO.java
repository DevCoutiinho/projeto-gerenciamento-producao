package com.marcoscoutinho.gerenciadorproducao.product.dto;

import com.marcoscoutinho.gerenciadorproducao.composition.dto.CompositionDTO;
import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;

public record ProductCreateDTO(
        @NotBlank(message = "O codigo é obrigatório")
        String code,

        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotNull(message = "O valor é obrigatório")
        @DecimalMin(message = "o valor deve ser maior que zero", value = "0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal amount,

        @NotEmpty(message = "A lista de composições não pode ser vazia")
        @Valid
        List<CompositionDTO> composition

) {
}
