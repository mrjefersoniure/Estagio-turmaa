package com.turmaa.helpdesk.domain.dtos;

import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.turmaa.helpdesk.domain.Cliente;

/**
 * DTO (Data Transfer Object) usado para transferir dados da entidade Cliente.
 * Usado principalmente em requisições/respostas da API, ocultando campos sensíveis e formatando dados.
 */
public class ClienteDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    // Identificador único do cliente
    private Integer id;

    @NotBlank(message = "O campo NOME é obrigatório")
    private String nome;

    @NotBlank(message = "O campo CPF é obrigatório")
    private String cpf;

    @NotBlank(message = "O campo E-MAIL é obrigatório")
    @Email(message = "E-mail inválido")
    private String email;

    @NotBlank(message = "O campo SENHA é obrigatório")
    private String senha;

    // Lista de códigos inteiros representando os perfis (ex: ADMIN = 0, CLIENTE = 1)
    private List<Integer> perfis;

    // Data de criação do cliente (formatada como dd/MM/yyyy)
    @JsonFormat(pattern = "dd/MM/yyyy")
    private String dataCriacao;

    /**
     * Construtor padrão exigido por frameworks de serialização (ex: Jackson).
     */
    public ClienteDTO() {}

    /**
     * Construtor que recebe uma entidade Cliente e popula o DTO com seus dados.
     * @param obj A instância da entidade Cliente
     */
    public ClienteDTO(Cliente obj) {
        this.id = obj.getId();
        this.nome = obj.getNome();
        this.cpf = obj.getCpf();
        this.email = obj.getEmail();
        this.senha = obj.getSenha();

        // Converte os enums dos perfis para uma lista de seus códigos inteiros
        this.perfis = obj.getPerfis().stream()
                         .map(x -> x.getCodigo()).collect(Collectors.toList());

        // Converte a data para String (formato ISO), ou ajuste para formatar
        this.dataCriacao = obj.getDataCriacao().toString();
    }

    // ========== Getters e Setters ==========

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public List<Integer> getPerfis() { return perfis; }
    public void setPerfis(List<Integer> perfis) { this.perfis = perfis; }

    public String getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(String dataCriacao) { this.dataCriacao = dataCriacao; }
}
