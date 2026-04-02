package com.ecommerce.relationship.presentation.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponseDTO (
        LocalDateTime time,
        String message,
        int status,
        Map<String, String> errors
){
}
