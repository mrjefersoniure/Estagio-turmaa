package com.turmaa.helpdesk.resources.exceptions;

import java.util.ArrayList;
import java.util.List;

import com.turmaa.helpdesk.service.exceptions.FieldMessage;

// Classe que representa um erro de validação detalhado, herdando de StandardError
public class ValidationError extends StandardError {

    private static final long serialVersionUID = 1L;

    // Lista para armazenar mensagens específicas de erro de campo
    private List<FieldMessage> errors = new ArrayList<>();

    // Construtor padrão
    public ValidationError() {
        super();
    }

    // Construtor que inicializa os atributos da superclasse StandardError
    public ValidationError(Long timestamp, Integer status, String error, String message, String path) {
        super(timestamp, status, error, message, path);
    }

    /**
     * Adiciona um erro específico de campo à lista de erros
     * 
     * @param fieldName - nome do campo que gerou o erro
     * @param message - mensagem de erro associada ao campo
     */
    public void addError(String fieldName, String message) {
        errors.add(new FieldMessage(fieldName, message));
    }

    // Getter para retornar a lista de erros específicos de campo
    public List<FieldMessage> getErrors() {
        return errors;
    }
}
