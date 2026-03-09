package com.marcoscoutinho.gerenciadorproducao.rawmaterial.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "materia_prima")
public class RawMaterial {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(name = "quantidade_estoque", nullable = false, precision = 10, scale = 2)
   private BigDecimal stockQuantity = BigDecimal.ZERO;

    @Column(name = "unidade_medida", nullable = false)
    private String unitOfMeasure;

    public RawMaterial(String code, String name, BigDecimal stockQuantity, String unitOfMeasure) {

        if (invalidField(code))
            throw new IllegalArgumentException("Código é obrigatório");

        if (invalidField(name))
            throw new IllegalArgumentException("Nome é obrigatório");

        if (invalidField(stockQuantity))
            throw new IllegalArgumentException("Quantidade inválida");

        if (invalidField(unitOfMeasure))
            throw new IllegalArgumentException("Unidade de medida é obrigatória");

        this.code = code;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.unitOfMeasure = unitOfMeasure;
    }

    public void addStock(BigDecimal stockQuantity) {
        if (invalidField(stockQuantity))
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");

        this.stockQuantity = this.stockQuantity.add(stockQuantity);
    }

    public void removeStock(BigDecimal stockQuantity) {
        if (invalidField(stockQuantity))
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");

        if (this.stockQuantity.compareTo(stockQuantity) < 0)
            throw new IllegalArgumentException("Estoque insuficiente");

        this.stockQuantity = this.stockQuantity.subtract(stockQuantity);
    }

    public void updateStock(BigDecimal stockQuantity) {
        if (invalidField(stockQuantity))
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");

        this.stockQuantity = stockQuantity;
    }

    public void updateName(String newName) {
        if (invalidField(newName))
            throw new IllegalArgumentException("Nome inválido");

        this.name = newName;
    }

    public void updateUnitOfMeasure(String newUnitOfMeasure){
        if(invalidField(newUnitOfMeasure))
            throw new IllegalArgumentException("Unidade de medida inválida");

        this.unitOfMeasure = newUnitOfMeasure;
    }

    private static <T> boolean invalidField(T field){
        return switch (field) {
            case null -> true;
            case String s -> s.isBlank();
            case BigDecimal b -> b.compareTo(BigDecimal.ZERO) <= 0;
            default -> false;
        };

    }
}
