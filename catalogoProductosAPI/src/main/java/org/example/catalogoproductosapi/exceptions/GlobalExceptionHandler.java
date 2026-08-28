package org.example.catalogoproductosapi.exceptions;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage())
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(
                HttpStatus.BAD_REQUEST, "Datos invalidos", errores
        ));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, Object>> handleConstraintViolation(ConstraintViolationException ex) {
        Map<String, String> errores = new LinkedHashMap<>();
        ex.getConstraintViolations().forEach(violation -> {
            String campo = violation.getPropertyPath().toString();
            errores.put(campo, violation.getMessage());
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(
                HttpStatus.BAD_REQUEST, "Datos invalidos", errores
        ));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleJsonMalformado(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body(
                HttpStatus.BAD_REQUEST, "El JSON enviado no tiene un formato valido", null
        ));
    }

    @ExceptionHandler(IdInvalidoException.class)
    public ResponseEntity<Map<String, Object>> handleIdInvalido(IdInvalidoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(
                HttpStatus.NOT_FOUND, ex.getMessage(), null
        ));
    }

    @ExceptionHandler(SkuInvalidoException.class)
    public ResponseEntity<Map<String, Object>> handleSkuInvalido(SkuInvalidoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body(
                HttpStatus.NOT_FOUND, ex.getMessage(), null
        ));
    }

    private Map<String, Object> body(HttpStatus status, String mensaje, Map<String, String> errores) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", Instant.now().toString());
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", mensaje);
        if (errores != null && !errores.isEmpty()) {
            body.put("errors", errores);
        }
        return body;
    }
}