package com.turmaa.helpdesk.domain.dtos;

import java.io.Serializable;

import javax.validation.constraints.NotNull;

import com.turmaa.helpdesk.domain.Tecnico;

/**
 * DTO (Data Transfer Object) para a entidade Técnico.
 * Responsável por transferir dados do técnico entre as camadas da aplicação.
 */
public class TecnicoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    // Identificador único do técnico
    private Integer id;

    @NotNull(message = "O campo NOME é obrigatório")
    private String nome;

    @NotNull(message = "O campo CPF é obrigatório")
    private String cpf;

    @NotNull(message = "O campo EMAIL é obrigatório")
    private String email;

    @NotNull(message = "O campo SENHA é obrigatório")
    private String senha;

    /**
     * Construtor padrão exigido por frameworks como o Jackson.
     */
    public TecnicoDTO() {
        super();
    }

    /**
     * Construtor que popula o DTO com os dados da entidade Técnico.
     * @param obj Instância da entidade Técnico
     */
    public TecnicoDTO(Tecnico obj) {
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.cpf = obj.getCpf();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();
    }

    // ========== Getters e Setters ==========

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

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
