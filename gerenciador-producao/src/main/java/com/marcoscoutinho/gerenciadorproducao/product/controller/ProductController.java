package com.marcoscoutinho.gerenciadorproducao.product.controller;

import com.marcoscoutinho.gerenciadorproducao.dto.ApiResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductCreateDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.product.dto.ProductUpdateDTO;
import com.marcoscoutinho.gerenciadorproducao.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/product")
@Tag(name = "Product", description = "Endpoints para gerenciamento de produtos e suas receitas de matérias-primas")
public class ProductController {

    private final ProductService productService;

    @GetMapping()
    @Operation(
            summary = "Listar todos os produtos",
            description = "Retorna uma lista contendo todos os produtos cadastrados no sistema, incluindo os itens de suas composições (receitas)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de produtos retornada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<List<ProductResponseDTO>>> listAll(){
        List<ProductResponseDTO> productResponseDTOList= productService.listAll();

        ApiResponseDTO<List<ProductResponseDTO>> listApiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Produtos retornados com sucesso",
                productResponseDTOList,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.OK).body(listApiResponseDTO);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar um produto pelo ID",
            description = "Busca um produto específico pelo seu identificador único. Retorna erro 404 caso o produto não exista no banco de dados."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> findById(@PathVariable Long id){
        ProductResponseDTO product = productService.findById(id);

        ApiResponseDTO<ProductResponseDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Produto encontrado com sucesso",
                product,
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }

    @PostMapping()
    @Operation(
            summary = "Cadastrar produto",
            description = "Cadastra um novo produto no sistema. Caso a lista de composições seja enviada, as matérias-primas serão vinculadas automaticamente à receita do produto."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Produto criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos ou regra de negócio violada (ex: código duplicado)"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> create(@Valid @RequestBody ProductCreateDTO dto){
        ProductResponseDTO product = productService.create(dto);

        ApiResponseDTO<ProductResponseDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.CREATED.value(),
                "Produto criado com sucesso",
                product,
                LocalDateTime.now()
        );

        return  ResponseEntity.status(HttpStatus.CREATED).body(apiResponseDTO);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Atualizar produto",
            description = "Atualiza os dados de um produto existente. Se uma nova lista de composições for enviada, a receita antiga será substituída pela nova."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> update(@PathVariable Long id, @Valid @RequestBody ProductUpdateDTO dto){
        ProductResponseDTO product = productService.update(id, dto);

        ApiResponseDTO<ProductResponseDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Produto atualizado com sucesso",
                product,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Deletar produto",
            description = "Remove permanentemente um produto do sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto deletado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<Void>> delete(@PathVariable Long id){
        productService.delete(id);

        ApiResponseDTO<Void> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Produto deletado com sucesso",
                null,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }
}