package com.marcoscoutinho.gerenciadorproducao.product.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductionPlanDTO(
        List<ProductionItemDTO> items,
        BigDecimal totalEstimatedSales
) {}