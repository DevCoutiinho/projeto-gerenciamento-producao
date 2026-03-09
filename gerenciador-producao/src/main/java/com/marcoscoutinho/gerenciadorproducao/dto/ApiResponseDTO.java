package com.marcoscoutinho.gerenciadorproducao.dto;

import java.time.LocalDateTime;

public record ApiResponseDTO<T>(
        int status,
        String message,
        T data,
        LocalDateTime timeStamp
) {
}
