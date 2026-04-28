package com.talibansari0104.inventory.exception;

import com.talibansari0104.inventory.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequest(BadRequestException ex) {

        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Bad Request")
                .error(ex.getMessage())
                .build();
        return ResponseEntity.badRequest().body(response);
    }



    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<?>> handleForbidden(ForbiddenException ex) {
        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Forbidden")
                .data(null)
                .error(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }


    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<?>> handleDuplicate(ResourceAlreadyExistsException ex) {
        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Resource already exists")
                .data(null)
                .error(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }



    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGeneric(Exception ex) {
        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Internal Server Error")
                .data(null)
                .error("Something went wrong")
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFound(ResourceNotFoundException ex) {
        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Resource Not Found")
                .data(null)
                .error(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }


    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<ApiResponse<?>> handleInvalidSort(PropertyReferenceException ex) {

        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Invalid sort field")
                .data(null)
                .error(ex.getMessage())
                .build();

        return ResponseEntity.badRequest().body(response);
    }


    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<?>> handleTypeMismatch(Exception ex) {

        ApiResponse<?> response = ApiResponse.builder()
                .success(false)
                .message("Invalid request parameter")
                .data(null)
                .error(ex.getMessage())
                .build();

        return ResponseEntity.badRequest().body(response);
    }
}
