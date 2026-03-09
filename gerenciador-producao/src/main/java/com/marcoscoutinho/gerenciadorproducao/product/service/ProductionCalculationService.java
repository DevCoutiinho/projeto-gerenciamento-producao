package com.marcoscoutinho.gerenciadorproducao.product.service;

import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductionItemDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductionPlanDTO;
import com.marcoscoutinho.gerenciadorproducao.product.model.Product;
import com.marcoscoutinho.gerenciadorproducao.product.repository.ProductRepository;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.repository.RawMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductionCalculationService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public ProductionPlanDTO calculateOptimalProduction() {

        List<Product> products = productRepository.findAll().stream()
                .sorted((p1,p2) -> p2.getAmount().compareTo(p1.getAmount()))
                .toList();

        Map<Long, BigDecimal> simulatedStock = rawMaterialRepository.findAll().stream()
                .collect(Collectors.toMap(RawMaterial::getId, RawMaterial::getStockQuantity));

        List<ProductionItemDTO> suggestions = new ArrayList<>();
        BigDecimal grandTotalSales = BigDecimal.ZERO;

        for (Product product : products) {
            if (product.getComposition().isEmpty()) continue;

            BigDecimal maxProduceableUnits = calculateMaxUnits(product, simulatedStock);

            if (maxProduceableUnits.compareTo(BigDecimal.ZERO) > 0) {

                consumeStock(product, maxProduceableUnits, simulatedStock);

                BigDecimal totalSalesForProduct = product.getAmount().multiply(maxProduceableUnits);
                suggestions.add(new ProductionItemDTO(
                        product.getId(),
                        product.getName(),
                        maxProduceableUnits.intValue(),
                        totalSalesForProduct
                ));

                grandTotalSales = grandTotalSales.add(totalSalesForProduct);
            }
        }

        return new ProductionPlanDTO(suggestions, grandTotalSales);
    }

    private BigDecimal calculateMaxUnits(Product product, Map<Long, BigDecimal> currentStock) {
        BigDecimal bottleneck = null;

        for (ProductComposition comp : product.getComposition()) {
            BigDecimal availableRawMaterial = currentStock.getOrDefault(comp.getRawMaterial().getId(), BigDecimal.ZERO);
            BigDecimal requiredRawMaterial = comp.getRequiredQuantity();

            BigDecimal possibleUnits = availableRawMaterial.divideToIntegralValue(requiredRawMaterial);

            if (bottleneck == null || possibleUnits.compareTo(bottleneck) < 0) {
                bottleneck = possibleUnits;
            }
        }
        return bottleneck == null ? BigDecimal.ZERO : bottleneck;
    }

    private void consumeStock(Product product, BigDecimal unitsToProduce, Map<Long, BigDecimal> currentStock) {
        for (ProductComposition comp : product.getComposition()) {
            Long rawMaterialId = comp.getRawMaterial().getId();
            BigDecimal consumedAmount = comp.getRequiredQuantity().multiply(unitsToProduce);

            BigDecimal remainingStock = currentStock.get(rawMaterialId).subtract(consumedAmount);
            currentStock.put(rawMaterialId, remainingStock);
        }
    }
}