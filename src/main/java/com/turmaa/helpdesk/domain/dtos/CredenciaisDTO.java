package com.turmaa.helpdesk.domain.dtos;

import java.io.Serializable;

/**
 * DTO responsável por encapsular os dados de login do usuário.
 * Usado na autenticação (normalmente na rota /login).
 */
public class CredenciaisDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    // E-mail do usuário (usado como username na autenticação)
    private String email;

    // Senha do usuário (autenticação)
    private String senha;

    /**
     * Construtor padrão necessário para frameworks como Jackson.
     */
    public CredenciaisDTO() {}

    // Getters e Setters

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
