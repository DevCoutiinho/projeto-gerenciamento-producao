package com.marcoscoutinho.gerenciadorproducao.composition.model;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EqualsAndHashCode
public class ProductCompositionId implements Serializable {

    private Long productId;
    private Long rawMaterialId;
}
