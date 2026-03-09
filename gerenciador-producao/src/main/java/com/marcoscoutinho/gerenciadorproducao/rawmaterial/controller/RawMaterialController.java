package com.marcoscoutinho.gerenciadorproducao.rawmaterial.controller;

import com.marcoscoutinho.gerenciadorproducao.dto.ApiResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialCreateDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.dto.RawMaterialUpdateDTO;
import com.marcoscoutinho.gerenciadorproducao.rawmaterial.service.RawMaterialService;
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
@RequestMapping("api/rawMaterial")
@Tag(name = "Raw Material", description = "Endpoints para gerenciamento de estoque e cadastro de matérias-primas")
public class RawMaterialController {

    private final RawMaterialService rawMaterialService;

    @GetMapping()
    @Operation(
            summary = "Listar todas as matérias-primas",
            description = "Retorna uma lista contendo todas as matérias-primas cadastradas no sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = " Lista de matérias-primas retornadas com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<List<RawMaterialResponseDTO>>> listAll(){
        List<RawMaterialResponseDTO> rawMaterialResponseDTOList = rawMaterialService.listAll();

        ApiResponseDTO<List<RawMaterialResponseDTO>> listApiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Dados retornados com sucesso",
                rawMaterialResponseDTOList,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.OK).body(listApiResponseDTO);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Buscar uma matéria-prima pelo id",
            description = "Busca uma matéria-prima específica pelo seu identificador único."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Matéria-prima retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Matéria-prima não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<RawMaterialResponseDTO>> findById(@PathVariable Long id){
        RawMaterialResponseDTO rawMaterialDTO= rawMaterialService.findById(id);

        ApiResponseDTO<RawMaterialResponseDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Matéria-prima encontrada com sucesso",
                rawMaterialDTO,
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }

    @PostMapping()
    @Operation(
            summary = "Cadastrar matéria-prima",
            description = "Cadastra uma nova matéria-prima no estoque."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Matéria-prima criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos ou regra de negócio violada (ex: código duplicado)"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<RawMaterialResponseDTO>> save(@Valid @RequestBody RawMaterialCreateDTO dto){
        RawMaterialResponseDTO rawMaterialSaveDTO = rawMaterialService.save(dto);

        ApiResponseDTO<RawMaterialResponseDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.CREATED.value(),
                "Matéria-prima criada com sucesso",
                rawMaterialSaveDTO ,
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponseDTO);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Atualizar matéria-prima",
            description = "Atualiza os dados parciais ou totais de uma matéria-prima existente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Matéria-prima atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos"),
            @ApiResponse(responseCode = "404", description = "Matéria-prima não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<RawMaterialResponseDTO>> update(@PathVariable Long id, @Valid @RequestBody RawMaterialUpdateDTO dto){
        RawMaterialResponseDTO rawMaterialUpdateDTO = rawMaterialService.update(id, dto);

        ApiResponseDTO<RawMaterialResponseDTO> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Matéria-prima atualizada com sucesso",
                rawMaterialUpdateDTO,
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Deletar matéria-prima",
            description = "Remove uma matéria-prima do sistema."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Matéria-prima deletada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Parâmetros inválidos"),
            @ApiResponse(responseCode = "404", description = "Matéria-prima não encontrada"),
            @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ResponseEntity<ApiResponseDTO<Void>> delete(@PathVariable Long id){
        rawMaterialService.delete(id);

        ApiResponseDTO<Void> apiResponseDTO = new ApiResponseDTO<>(
                HttpStatus.OK.value(),
                "Matéria-prima deletada com sucesso",
                null,
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.OK).body(apiResponseDTO);
    }
}