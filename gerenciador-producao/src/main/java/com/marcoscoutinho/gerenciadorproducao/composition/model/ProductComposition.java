package com.marcoscoutinho.gerenciadorproducao.composition.model;

import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;
import com.marcoscoutinho.gerenciadorproducao.product.model.Product;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "produto_composicao")
public class ProductComposition {

    @EmbeddedId
    private ProductCompositionId id = new ProductCompositionId();

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name = "produto_id", nullable = false)
    private Product product;

    @ManyToOne
    @MapsId("rawMaterialId")
    @JoinColumn(name = "materia_prima_id", nullable = false)
    private RawMaterial rawMaterial;

    @Column(name = "quantidade_necessaria", nullable = false, precision = 10, scale = 2)
    private BigDecimal requiredQuantity;

    public ProductComposition(Product product, RawMaterial rawMaterial, BigDecimal requiredQuantity) {

        if (invalidField(product))
            throw new IllegalArgumentException("O produto é obrigatório");

        if (invalidField(rawMaterial))
            throw new IllegalArgumentException("A matéria-prima é obrigatória");

        if (invalidField(requiredQuantity))
            throw new IllegalArgumentException("A quantidade necessária deve ser maior que zero");

        this.product = product;
        this.rawMaterial = rawMaterial;
        this.requiredQuantity = requiredQuantity;
    }

    public void setProduct(Product product) {
        if (invalidField(product))
            throw new IllegalArgumentException("O produto não pode ser nulo");
        this.product = product;
    }

    public void updateRequiredQuantity(BigDecimal newRequiredQuantity) {
        if (invalidField(newRequiredQuantity))
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        this.requiredQuantity = newRequiredQuantity;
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
