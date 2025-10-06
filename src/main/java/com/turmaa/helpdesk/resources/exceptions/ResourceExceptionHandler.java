package com.turmaa.helpdesk.resources.exceptions;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.turmaa.helpdesk.service.exceptions.DataIntegrityViolationException;
import com.turmaa.helpdesk.service.exceptions.ObjectNotFoundException;

@ControllerAdvice 
public class ResourceExceptionHandler {

    /**
     * Método para tratar exceção do tipo ObjectNotFoundException.
     * Retorna uma resposta HTTP 404 com um objeto StandardError detalhando o erro.
     * 
     * @param ex - exceção capturada
     * @param request - requisição HTTP que causou a exceção
     * @return ResponseEntity contendo o erro formatado
     */
    @ExceptionHandler(ObjectNotFoundException.class) 
    public ResponseEntity<StandardError> objectNotFoundException(ObjectNotFoundException ex,
            HttpServletRequest request) {
    
        StandardError error = new StandardError(System.currentTimeMillis(), HttpStatus.NOT_FOUND.value(),
                "Object Not Found", ex.getMessage(), request.getRequestURI());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Método para tratar exceção do tipo DataIntegrityViolationException.
     * Retorna uma resposta HTTP 400 com detalhes sobre violação de integridade de dados.
     * 
     * @param ex - exceção capturada
     * @param request - requisição HTTP que causou a exceção
     * @return ResponseEntity contendo o erro formatado
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<StandardError> dataIntegrityViolationException(DataIntegrityViolationException ex,
            HttpServletRequest request) {

        StandardError error = new StandardError(System.currentTimeMillis(), HttpStatus.BAD_REQUEST.value(),
                "Data Violation", ex.getMessage(), request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    
    /**
     * Método para tratar exceções de validação de argumentos inválidos (ex. @Valid).
     * Captura erros de validação de campos e retorna um objeto ValidationError com detalhes.
     * 
     * @param ex - exceção capturada
     * @param request - requisição HTTP que causou a exceção
     * @return ResponseEntity contendo os erros de validação
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardError> ValidationErrors(MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        ValidationError errors = new ValidationError(System.currentTimeMillis(), HttpStatus.BAD_REQUEST.value(),
                "Fields Validation Error", "Erro na validação dos campos", request.getRequestURI());

        // Itera sobre os erros de campo para incluir detalhes no objeto ValidationError
        for(FieldError x : ex.getBindingResult().getFieldErrors()) {
            errors.addError(x.getField(), x.getDefaultMessage());
        }
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

}
