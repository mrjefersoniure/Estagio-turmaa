package com.turmaa.helpdesk.domain;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.OneToMany;

import com.turmaa.helpdesk.domain.dtos.TecnicoDTO;
import com.turmaa.helpdesk.domain.enums.Perfil;

/**
 * Entidade de domínio que representa um Técnico no sistema Help Desk.
 * Estende a classe abstrata Pessoa e herda seus atributos e comportamentos.
 */
@Entity
public class Tecnico extends Pessoa {

    private static final long serialVersionUID = 1L;

    /**
     * Lista de chamados associados ao técnico.
     * Um técnico pode estar vinculado a vários chamados.
     */
    @OneToMany(mappedBy = "tecnico") // Relacionamento 1:N com Chamado
    private List<Chamado> chamados = new ArrayList<>();

    // ====== Construtores ======

    /**
     * Construtor padrão. Sempre atribui o perfil de TÉCNICO à pessoa.
     */
    public Tecnico() {
        super();
        addPerfil(Perfil.TECNICO);
    }

    /**
     * Construtor completo com todos os atributos herdados de Pessoa.
     * Também atribui o perfil de TÉCNICO.
     */
    public Tecnico(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.TECNICO);
    }

    /**
     * Construtor que aceita um DTO de Técnico.
     * Facilita a conversão de dados recebidos via API para a entidade.
     */
    public Tecnico(TecnicoDTO dto) {
        this.id = dto.getId();
        this.nome = dto.getNome();
        this.cpf = dto.getCpf();
        this.email = dto.getEmail();
        this.senha = dto.getSenha();
        addPerfil(Perfil.TECNICO);
    }

    // ====== Getters e Setters ======

    public List<Chamado> getChamados() {
        return chamados;
    }

    public void setChamados(List<Chamado> chamados) {
        this.chamados = chamados;
    }
}
