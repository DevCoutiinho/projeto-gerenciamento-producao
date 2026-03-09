package com.marcoscoutinho.gerenciadorproducao.product.model;

import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "produto")
public class Product {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo",unique = true, nullable = false, length = 40)
    private String code;

    @Column(name = "nome", nullable = false)
    private String name;

    @Column(name = "valor", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount = BigDecimal.ZERO;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductComposition> composition = new ArrayList<>();

    public Product(String code, String name, BigDecimal amount) {

        if(invalidField(code))
            throw new IllegalArgumentException("Código é obrigatório");

        if (invalidField(name))
            throw new IllegalArgumentException("Nome é obrigatório");

        if (invalidField(amount))
            throw new IllegalArgumentException("Valor inválido");

        this.code = code;
        this.name = name;
        this.amount = amount;
    }

    public void addIngredient(ProductComposition ingredient) {
        if (invalidField(ingredient))
            throw new IllegalArgumentException("Ingrediente não pode ser nulo");

        ingredient.setProduct(this);
        this.composition.add(ingredient);
    }

    public void clearIngredients() {
        this.composition.clear();
    }

    public void updateAmount(BigDecimal newAmount) {
        if (invalidField(newAmount))
            throw new IllegalArgumentException("O novo valor não pode ser nulo ou negativo");
        this.amount = newAmount;
    }

    public void updateName(String newName) {
        if (invalidField(newName))
            throw new IllegalArgumentException("Nome inválido");

        this.name = newName;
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
