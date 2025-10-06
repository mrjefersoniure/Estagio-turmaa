package com.turmaa.helpdesk.domain;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.turmaa.helpdesk.domain.enums.Perfil;

/**
 * Classe abstrata base para entidades como Cliente e Técnico.
 * Implementa a estrutura comum: nome, cpf, email, senha, perfis, data de criação, etc.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED) // Herança JPA: cria tabelas separadas para subclasses
public abstract class Pessoa implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID auto-incremento
    protected Integer id;

    @NotNull(message = "O campo NOME é obrigatório")
    protected String nome;

    @NotNull(message = "O campo CPF é obrigatório")
    @Column(unique = true) // Garante unicidade do CPF
    protected String cpf;

    @Email(message = "O campo EMAIL deve ser válido")
    @Column(unique = true) // Email também deve ser único
    protected String email;

    @NotNull(message = "O campo SENHA é obrigatório")
    protected String senha;

    /**
     * Perfis de acesso da pessoa.
     * Usa Integer internamente para facilitar persistência no banco de dados.
     */
    @ElementCollection(fetch = FetchType.EAGER) // sempre carrega os perfis junto com a pessoa
    @CollectionTable(name = "PERFIS") // tabela intermediária PERFIS
    protected Set<Integer> perfis = new HashSet<>();

    @JsonFormat(pattern = "dd/MM/yyyy") // Formato da data no JSON
    protected LocalDate dataCriacao = LocalDate.now(); // Data padrão de criação

    // ====== Construtores ======

    public Pessoa() {
        super();
        addPerfil(Perfil.CLIENTE); // perfil padrão
    }

    public Pessoa(Integer id, String nome, String cpf, String email, String senha) {
        super();
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
        addPerfil(Perfil.CLIENTE); // pode ser alterado nas subclasses
    }

    // ====== Getters e Setters ======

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

    /**
     * Converte os códigos de perfil (inteiros) para os enums `Perfil`.
     */
    public Set<Perfil> getPerfis() {
        return perfis.stream().map(Perfil::toEnum).collect(Collectors.toSet());
    }

    /**
     * Adiciona um perfil ao Set, salvando apenas o código do enum.
     */
    public void addPerfil(Perfil perfil) {
        this.perfis.add(perfil.getCodigo());
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    // ====== hashCode e equals (baseado em ID e CPF) ======

    @Override
    public int hashCode() {
        return Objects.hash(cpf, id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pessoa other = (Pessoa) obj;
        return Objects.equals(cpf, other.cpf) && Objects.equals(id, other.id);
    }
}
