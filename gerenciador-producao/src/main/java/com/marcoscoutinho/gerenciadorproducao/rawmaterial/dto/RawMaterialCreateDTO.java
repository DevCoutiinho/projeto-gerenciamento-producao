package com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RawMaterialCreateDTO(

        @NotBlank(message = "O codigo é obrigatório")
        String code,

        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotNull
        @DecimalMin(message = "A quantidade deve ser maior que zero", value = "0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal stockQuantity,

        @NotBlank(message = "A unidade de medida é obrigatória")
        String unitOfMeasure

) {
}
