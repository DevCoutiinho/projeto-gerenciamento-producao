package com.marcoscoutinho.gerenciadorproducao.product.service;

import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductionPlanDTO;
import com.marcoscoutinho.gerenciadorproducao.product.model.Product;
import com.marcoscoutinho.gerenciadorproducao.product.repository.ProductRepository;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.repository.RawMaterialRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductionCalculationServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private RawMaterialRepository rawMaterialRepository;

    @InjectMocks
    private ProductionCalculationService calculationService;

    @Test
    @DisplayName("Deve priorizar o produto mais caro e calcular o lucro máximo corretamente")
    void shouldPrioritizeMoreExpensiveProductAndCalculateCorrectly() {

        RawMaterial madeira = createRawMaterial(1L, "MP-01", "Madeira", "100.00");

        Product mesa = createProduct(1L, "PRD-01", "Mesa", "500.00");
        mesa.addIngredient(new ProductComposition(mesa, madeira, new BigDecimal("40.00")));

        Product cadeira = createProduct(2L, "PRD-02", "Cadeira", "100.00");
        cadeira.addIngredient(new ProductComposition(cadeira, madeira, new BigDecimal("10.00")));

        when(rawMaterialRepository.findAll()).thenReturn(List.of(madeira));
        when(productRepository.findAll()).thenReturn(List.of(cadeira, mesa));

        ProductionPlanDTO plan = calculationService.calculateOptimalProduction();

        assertEquals(new BigDecimal("1200.00"), plan.totalEstimatedSales());
        assertEquals(2, plan.items().size());

        assertEquals("Mesa", plan.items().get(0).productName());
        assertEquals(2, plan.items().get(0).quantityToProduce());

        assertEquals("Cadeira", plan.items().get(1).productName());
        assertEquals(2, plan.items().get(1).quantityToProduce());
    }


    private Product createProduct(Long id, String code, String name, String amount) {
        Product p = new Product(code, name, new BigDecimal(amount));
        ReflectionTestUtils.setField(p, "id", id);
        return p;
    }

    private RawMaterial createRawMaterial(Long id, String code, String name, String stock) {
        RawMaterial rm = new RawMaterial(code, name, new BigDecimal(stock), "UN");
        ReflectionTestUtils.setField(rm, "id", id);
        return rm;
    }
}