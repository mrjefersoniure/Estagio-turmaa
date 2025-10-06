package com.turmaa.helpdesk.service.exceptions;

/**
 * Classe auxiliar usada para transportar mensagens de erro de validação de campos.
 *
 * <p>É utilizada principalmente em respostas de exceções personalizadas para indicar
 * qual campo causou o erro e qual foi a mensagem associada a ele.</p>
 */
public class FieldMessage {

    /** Nome do campo que causou o erro */
    private String fieldName;

    /** Mensagem de erro associada ao campo */
    private String message;

    /**
     * Construtor padrão.
     */
    public FieldMessage() {}

    /**
     * Construtor com parâmetros.
     *
     * @param fieldName Nome do campo com erro
     * @param message   Mensagem de erro correspondente
     */
    public FieldMessage(String fieldName, String message) {
        this.fieldName = fieldName;
        this.message = message;
    }

    /**
     * Retorna o nome do campo que gerou a exceção.
     *
     * @return Nome do campo
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * Define o nome do campo que causou a exceção.
     *
     * @param fieldName Nome do campo
     */
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    /**
     * Retorna a mensagem de erro do campo.
     *
     * @return Mensagem de erro
     */
    public String getMessage() {
        return message;
    }

    /**
     * Define a mensagem de erro do campo.
     *
     * @param message Mensagem descritiva do erro
     */
    public void setMessage(String message) {
        this.message = message;
    }
}
