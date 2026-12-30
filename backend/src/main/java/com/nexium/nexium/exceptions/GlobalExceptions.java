package com.nexium.nexium.exceptions;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.nexium.nexium.dto.MessageDTO;
import com.nexium.nexium.dto.ValidationDTO;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptions {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageDTO<String>> generalException(Exception e, HttpServletRequest request) {
        return ResponseEntity.internalServerError().body(new MessageDTO<>(true, e.getMessage())
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageDTO<List<ValidationDTO>>> methodArgumentNotValidException(MethodArgumentNotValidException e,HttpServletRequest request) {
        List<ValidationDTO> errors = new ArrayList<>();
        BindingResult results = e.getBindingResult();
        for (FieldError e2: results.getFieldErrors()) {
            errors.add( new ValidationDTO(e2.getField(), e2.getDefaultMessage()) );
        }
        return ResponseEntity.badRequest().body( new MessageDTO<>(true, errors));
    }

    @ExceptionHandler(InvalidValidationCodeException.class)
    public ResponseEntity<MessageDTO<String>> invalidValidationCodeException(InvalidValidationCodeException e, HttpServletRequest request) {
        return ResponseEntity.badRequest().body( new MessageDTO<>(true, e.getMessage()));
    } 

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<MessageDTO<String>> resourceNotFoundException(ResourceNotFoundException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new MessageDTO<>(true, e.getMessage()));
    } 

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<MessageDTO<String>> duplicateResourceException(DuplicateResourceException e, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new MessageDTO<>(true, e.getMessage()));
    }

}
