package com.marcoscoutinho.gerenciadorproducao.product.dto;

import java.math.BigDecimal;

public record ProductionItemDTO(
        Long productId,
        String productName,
        Integer quantityToProduce,
        BigDecimal totalSalesValue
) {}