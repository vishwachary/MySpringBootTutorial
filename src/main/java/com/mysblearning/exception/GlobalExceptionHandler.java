package com.mysblearning.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<ErrorResponse> handleWebClientResponseException(WebClientResponseException ex) {

        // Try to parse the server error body (JSON) into a message
        String errorMessage = ex.getResponseBodyAsString();
        try {
            // Assuming server sends JSON { "errors": [ "..." ] }
            var node = objectMapper.readTree(errorMessage);
            if (node.has("errors")) {
                ErrorResponse errors = (ErrorResponse) objectMapper.convertValue(node.get("errors"), List.class);
                ErrorResponse response = new ErrorResponse(
                        LocalDateTime.now(),
                        ex.getRawStatusCode(),
                        ex.getStatusText(),
                        (List<String>) errors
                );
                return ResponseEntity.status(ex.getRawStatusCode()).body(response);
            }
        } catch (Exception e) {
            // fallback to raw response
        }

        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                ex.getRawStatusCode(),
                ex.getStatusText(),
                Collections.singletonList(errorMessage)
        );

        return ResponseEntity.status(ex.getRawStatusCode()).body(response);
    }

    @ExceptionHandler(DepartmentNotFoundException.class) 
    public ResponseEntity<ErrorResponse> handleDepartmentNotFoundException(DepartmentNotFoundException ex) {
        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                ex.getSuppressed().length,
                ex.getLocalizedMessage(),
                Collections.singletonList(ex.getLocalizedMessage())
        );
        return ResponseEntity.status(Integer.parseInt(ex.getMessage())).body(response);
    }
}
