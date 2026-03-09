package com.marcoscoutinho.gerenciadorproducao.rawmaterial.repository;

import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RawMaterialRepository extends JpaRepository<RawMaterial, Long> {

    boolean existsByCode(String code);
}
