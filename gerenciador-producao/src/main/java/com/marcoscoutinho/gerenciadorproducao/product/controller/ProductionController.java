package com.marcoscoutinho.gerenciadorproducao.product.controller;

import com.marcoscoutinho.gerenciadorproducao.dto.ApiResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductionPlanDTO;
import com.marcoscoutinho.gerenciadorproducao.product.service.ProductionCalculationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/production")
@RequiredArgsConstructor
@Tag(name = "Production", description = "Endpoints para cálculo e gestão de produção")
public class ProductionController {

    private final ProductionCalculationService calculationService;

    @Operation(
            summary = "Gera o plano de produção ideal",
            description = "Analisa o estoque atual de matérias-primas e sugere quais produtos fabricar para obter o MAIOR VALOR TOTAL de venda."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Plano de produção calculado com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor ao processar o cálculo")

    })
    @GetMapping("/optimal-plan")
    public ResponseEntity<ApiResponseDTO<ProductionPlanDTO>> getOptimalProductionPlan() {
        ProductionPlanDTO plan = calculationService.calculateOptimalProduction();

        ApiResponseDTO<ProductionPlanDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Lista de sugestões calculadas",
                plan,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }
}