package com.turmaa.helpdesk.domain;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.turmaa.helpdesk.domain.dtos.ChamadoDTO;
import com.turmaa.helpdesk.domain.enums.Prioridade;
import com.turmaa.helpdesk.domain.enums.Status;

/**
 * Entidade JPA que representa um Chamado no sistema de HelpDesk.
 * Armazena informações como título, observações, status, prioridade,
 * data de abertura/fechamento e os relacionamentos com Técnico e Cliente.
 */
@Entity
public class Chamado implements Serializable {
    private static final long serialVersionUID = 1L;

    // ====== Atributos ======

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Data de abertura no formato dia/mês/ano
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataAbertura = LocalDate.now();  // valor padrão: hoje

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFechamento;

    @NotNull(message = "O campo PRIORIDADE é obrigatório")
    private Integer prioridade;

    @NotNull(message = "O campo STATUS é obrigatório")
    private Integer status;

    @NotNull(message = "O campo TÍTULO é obrigatório")
    private String titulo;

    @NotNull(message = "O campo OBSERVAÇÕES é obrigatório")
    private String observacoes;

    // Relação muitos-para-um com Técnico
    @ManyToOne
    @JoinColumn(name = "tecnico_id")
    private Tecnico tecnico;

    // Relação muitos-para-um com Cliente
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    // ====== Construtores ======

    /**
     * Construtor padrão. Define prioridade como BAIXA e status como ANDAMENTO.
     */
    public Chamado() {
        super();
        setPrioridade(Prioridade.BAIXA);
        setStatus(Status.ANDAMENTO);
    }

    /**
     * Construtor completo para criação direta de um Chamado.
     */
    public Chamado(Integer id, Prioridade prioridade, Status status, String titulo,
                   String observacoes, Tecnico tecnico, Cliente cliente) {
        this.id = id;
        this.prioridade = (prioridade == null) ? null : prioridade.getCodigo();
        this.status = (status == null) ? null : status.getCodigo();
        this.titulo = titulo;
        this.observacoes = observacoes;
        this.tecnico = tecnico;
        this.cliente = cliente;
    }

    /**
     * Construtor que converte um DTO em entidade.
     * Usado para criar ou atualizar um Chamado a partir do ChamadoDTO.
     */
    public Chamado(ChamadoDTO dto, Tecnico tecnico, Cliente cliente) {
        this.id = dto.getId();
        this.titulo = dto.getTitulo();
        this.observacoes = dto.getObservacoes();
        this.prioridade = dto.getPrioridade();
        this.status = dto.getStatus();
        this.tecnico = tecnico;
        this.cliente = cliente;
    }

    // ====== Getters e Setters ======

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }
    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataFechamento() {
        return dataFechamento;
    }
    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public Prioridade getPrioridade() {
        return Prioridade.toEnum(prioridade);  // converte código para enum
    }
    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade.getCodigo();
    }

    public Status getStatus() {
        return Status.toEnum(status);  // converte código para enum
    }
    public void setStatus(Status status) {
        this.status = status.getCodigo();
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getObservacoes() {
        return observacoes;
    }
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Tecnico getTecnico() {
        return tecnico;
    }
    public void setTecnico(Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
