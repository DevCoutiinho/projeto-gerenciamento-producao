package com.marcoscoutinho.gerenciadorproducao.exception.handler;


import com.marcoscoutinho.gerenciadorproducao.dto.ApiResponseDTO;
import com.marcoscoutinho.gerenciadorproducao.exception.ResourceAlreadyExistsException;
import com.marcoscoutinho.gerenciadorproducao.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<ApiResponseDTO<Void>> resourceNotFoundHandler(ResourceNotFoundException ex){

        ApiResponseDTO apiResponseErroDTO = new ApiResponseDTO<>(HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                null,
                LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiResponseErroDTO);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
        ResponseEntity<ApiResponseDTO<Void>> resourceAlreadyExistsException(ResourceAlreadyExistsException ex){
            ApiResponseDTO apiResponseErroDTO = new ApiResponseDTO<>(HttpStatus.CONFLICT.value(),
                    ex.getMessage(),
                    null,
                    LocalDateTime.now());

            return ResponseEntity.status(HttpStatus.CONFLICT).body(apiResponseErroDTO);
        }

    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<ApiResponseDTO<Void>> illegalArgumentExceptionHandler (IllegalArgumentException ex){
        ApiResponseDTO apiResponseErroDTO = new ApiResponseDTO<>(HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                null,
                LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponseErroDTO);

    }
}

