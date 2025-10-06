package com.turmaa.helpdesk.service.exceptions;

/**
 * Exceção lançada quando um objeto requisitado não é encontrado no sistema.
 * 
 * <p>
 * Normalmente usada em serviços (service layer) ao tentar buscar uma entidade
 * por ID ou outro identificador e o resultado não for encontrado.
 * </p>
 */
public class ObjectNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Construtor que permite adicionar uma mensagem e uma causa à exceção.
     *
     * @param message Mensagem descritiva do erro
     * @param cause   Causa original da exceção (encadeamento)
     */
    public ObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construtor que permite adicionar apenas a mensagem da exceção.
     *
     * @param message Mensagem descritiva do erro
     */
    public ObjectNotFoundException(String message) {
        super(message);
    }
}
