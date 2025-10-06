package com.turmaa.helpdesk.domain;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.turmaa.helpdesk.domain.dtos.ClienteDTO;
import com.turmaa.helpdesk.domain.enums.Perfil;

/**
 * Entidade Cliente, que herda de Pessoa.
 * Representa os usuários que abrem chamados no sistema.
 */
@Entity
public class Cliente extends Pessoa {
    private static final long serialVersionUID = 1L;

    // Um cliente pode ter vários chamados. mappedBy indica que o lado "dono" é o atributo "cliente" na classe Chamado.
    @JsonIgnore // Evita serialização infinita ao retornar cliente -> chamado -> cliente...
    @OneToMany(mappedBy = "cliente")
    private List<Chamado> chamados = new ArrayList<>();

    // ====== Construtores ======

    /**
     * Construtor padrão. Define automaticamente o perfil CLIENTE.
     */
    public Cliente() {
        super();
        addPerfil(Perfil.CLIENTE); // garante que todo cliente tenha o perfil CLIENTE
    }

    /**
     * Construtor completo da entidade Cliente.
     */
    public Cliente(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.CLIENTE);
    }

    /**
     * Construtor baseado em DTO, usado para conversão de dados.
     */
    public Cliente(ClienteDTO dto) {
        this.id = dto.getId();
        this.nome = dto.getNome();
        this.cpf = dto.getCpf();
        this.email = dto.getEmail();
        this.senha = dto.getSenha();
        addPerfil(Perfil.CLIENTE); // garante que o perfil seja mantido
    }

    // ====== Getters e Setters ======

    public List<Chamado> getChamados() {
        return chamados;
    }

    public void setChamados(List<Chamado> chamados) {
        this.chamados = chamados;
    }
}
