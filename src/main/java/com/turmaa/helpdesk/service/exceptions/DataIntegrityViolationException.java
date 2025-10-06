package com.turmaa.helpdesk.service.exceptions;

/**
 * Exceção personalizada para violação de integridade de dados.
 *
 * <p>Esta exceção é lançada quando alguma regra de integridade do banco de dados
 * é violada, como duplicidade de CPF, e-mail, ou violação de chave estrangeira.</p>
 *
 * <p>Exemplo: tentativa de salvar um cliente com CPF já existente no sistema.</p>
 */
public class DataIntegrityViolationException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;

    /**
     * Construtor com mensagem e causa da exceção.
     *
     * @param message Mensagem descritiva do erro
     * @param cause   Causa original da exceção
     */
    public DataIntegrityViolationException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor com apenas a mensagem da exceção.
     *
     * @param message Mensagem descritiva do erro
     */
    public DataIntegrityViolationException(String message) {
        super(message);
    }
}
