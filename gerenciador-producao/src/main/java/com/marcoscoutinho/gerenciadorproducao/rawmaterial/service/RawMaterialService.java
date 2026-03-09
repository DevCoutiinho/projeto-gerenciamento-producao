package com.marcoscoutinho.gerenciadorproducao.rawmaterial.service;

import com.marcoscoutinho.gerenciadorproducao.exception.ResourceAlreadyExistsException;
import com.marcoscoutinho.gerenciadorproducao.exception.ResourceNotFoundException;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialCreateDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialUpdateDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.mapper.RawMaterialMapper;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.repository.RawMaterialRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RawMaterialService {

    private final RawMaterialRepository rawMaterialRepository;

    public List<RawMaterialResponseDTO> listAll(){
        List<RawMaterial> rawMaterialMList = rawMaterialRepository.findAll();

        return rawMaterialMList
                .stream()
                .map(RawMaterialMapper::toDTO)
                .toList();
    }

    public RawMaterialResponseDTO findById(Long id){
       return RawMaterialMapper.toDTO(getById(id));
    }

    @Transactional
    public RawMaterialResponseDTO save(RawMaterialCreateDTO dto){

        if(rawMaterialRepository.existsByCode(dto.code()))
            throw new ResourceAlreadyExistsException("Já existe uma matéria-prima com este código.");

        RawMaterial rawMaterialSave = rawMaterialRepository.save(RawMaterialMapper.toEntity(dto));
        return  RawMaterialMapper.toDTO(rawMaterialSave);
    }

    @Transactional
    public RawMaterialResponseDTO update(Long id, RawMaterialUpdateDTO dto){
        RawMaterial rawMaterial = getById(id);

        if (dto.name() != null){
            rawMaterial.updateName(dto.name());
        }

        if (dto.stockQuantity() != null){
            rawMaterial.updateStock(dto.stockQuantity());
        }

        if(dto.unitOfMeasure() != null){
            rawMaterial.updateUnitOfMeasure(dto.unitOfMeasure());
        }

        return RawMaterialMapper.toDTO(rawMaterialRepository.save(rawMaterial));

    }

    @Transactional
    public void delete(Long id){
        RawMaterial rawMaterial = getById(id);
        rawMaterialRepository.delete(rawMaterial);
    }

    private RawMaterial getById(Long id){
        return rawMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matéria-prima não encontrada"));
    }

}