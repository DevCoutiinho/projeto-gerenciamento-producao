package com.marcoscoutinho.gerenciadorproducao.rawmaterial.mapper;

import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialCreateDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;

public class RawMaterialMapper {

    public static RawMaterialResponseDTO toDTO(RawMaterial rawMaterial){
        return new RawMaterialResponseDTO(
                rawMaterial.getId(),
                rawMaterial.getCode(),
                rawMaterial.getName(),
                rawMaterial.getStockQuantity(),
                rawMaterial.getUnitOfMeasure()
        );
    }

    public static RawMaterial toEntity(RawMaterialCreateDTO dto){
        return new RawMaterial(
                dto.code(),
                dto.name(),
                dto.stockQuantity(),
                dto.unitOfMeasure()
        );
    }
}
