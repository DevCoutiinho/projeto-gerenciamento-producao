package com.marcoscoutinho.gerenciadorproducao.product.service;

import com.marcoscoutinho.gerenciadorproducao.composition.dto.CompositionDTO;
import com.marcoscoutinho.gerenciadorproducao.composition.model.ProductComposition;
import com.marcoscoutinho.gerenciadorproducao.exception.ResourceAlreadyExistsException;
import com.marcoscoutinho.gerenciadorproducao.exception.ResourceNotFoundException;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductCreateDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductUpdateDTO;
import com.marcoscoutinho.gerenciadorproducao.product.mapper.ProductMapper;
import com.marcoscoutinho.gerenciadorproducao.product.model.Product;
import com.marcoscoutinho.gerenciadorproducao.product.repository.ProductRepository;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.model.RawMaterial;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.repository.RawMaterialRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public List<ProductResponseDTO> listAll(){
      List<Product> productList = productRepository.findAll();

      return productList.stream()
              .map(ProductMapper::toDTO)
              .toList();
    }

    public ProductResponseDTO findById(Long id){
        return ProductMapper.toDTO(getById(id));
    }

    @Transactional
    public ProductResponseDTO create(ProductCreateDTO dto){

        if(productRepository.existsByCode(dto.code()))
            throw new ResourceAlreadyExistsException("Já existe um produto com este código.");

        Product product = ProductMapper.toEntity(dto);

        for (CompositionDTO ingredientDto : dto.composition()) {

            RawMaterial rawMaterial = rawMaterialRepository.findById(ingredientDto.rawMaterialId())
                    .orElseThrow(() -> new ResourceNotFoundException("Matéria-prima não encontrada com o ID: " + ingredientDto.rawMaterialId()));

            ProductComposition composition = new ProductComposition(product, rawMaterial, ingredientDto.quantity());
            product.addIngredient(composition);
        }
        return ProductMapper.toDTO(productRepository.save(product));
    }

    @Transactional
    public ProductResponseDTO update(Long id,ProductUpdateDTO dto){
      Product product = getById(id);

      if(dto.name() != null){
         product.updateName(dto.name());
      }

      if(dto.amount() != null){
          product.updateAmount(dto.amount());
      }

      if(dto.composition() != null){
          product.clearIngredients();

          productRepository.flush();

          for(CompositionDTO ingredientDto: dto.composition()){
              RawMaterial rawMaterial = rawMaterialRepository.findById(ingredientDto.rawMaterialId())
                      .orElseThrow(() ->new ResourceNotFoundException("Matéria-prima não encontrada com o ID: " + ingredientDto.rawMaterialId()) );

              ProductComposition newComposition = new ProductComposition(product, rawMaterial, ingredientDto.quantity());
              product.addIngredient(newComposition);

          }
      }

      return ProductMapper.toDTO(productRepository.save(product));
    }

    @Transactional
    public void delete(Long id){
        Product product = getById(id);
        productRepository.delete(product);
    }


    private Product getById(Long id){
        return  productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
    }
}
