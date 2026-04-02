package com.ecommerce.relationship.presentation.handler;

import com.ecommerce.relationship.domain.exception.DepartamentoNotFound;
import com.ecommerce.relationship.domain.exception.FuncionarioNotFound;
import com.ecommerce.relationship.presentation.dto.response.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleMethodArgument(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(
                        error -> {
                            errors.put(error.getField(), error.getDefaultMessage());
                        }
                );

        return buildResponse(HttpStatus.BAD_REQUEST, "Dados inválidos: verifique os campos obrigatórios.", errors);

    }

    @ExceptionHandler(DepartamentoNotFound.class)
    public ResponseEntity<ErrorResponseDTO> handleDepartamentoNotFound(DepartamentoNotFound ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    @ExceptionHandler(FuncionarioNotFound.class)
    public ResponseEntity<ErrorResponseDTO> handleFuncionarioNotFound(FuncionarioNotFound ex){
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), null);
    }

    public ResponseEntity<ErrorResponseDTO> buildResponse(HttpStatus status, String message, Map<String, String> errors){
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(
                LocalDateTime.now(),
                message,
                status.value(),
                errors
        );
        return ResponseEntity.status(status).body(errorResponseDTO);
    }
}
