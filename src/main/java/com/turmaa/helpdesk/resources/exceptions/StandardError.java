package com.turmaa.helpdesk.resources.exceptions;

import java.io.Serializable;

// Classe que representa um erro padrão para respostas REST, implementando Serializable para permitir serialização
public class StandardError implements Serializable {
	
	private static final long serialVersionUID = 1L;

	// Timestamp do erro (momento em milissegundos)
	private Long timestamp;
	
	// Código de status HTTP do erro (ex: 404, 400)
	private Integer status;
	
	// Mensagem resumida do erro (ex: "Not Found", "Bad Request")
	private String error;
	
	// Mensagem detalhada do erro (ex: descrição da exceção)
	private String message;
	
	// URI da requisição que gerou o erro
	private String path;
	
	// Construtor padrão
	public StandardError() {
		super();
	}
	
	// Construtor que inicializa todos os campos
	public StandardError(Long timestamp, Integer status, String error, String message, String path) {
		super();
		this.timestamp = timestamp;
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
	}

	// Getter e Setter para timestamp
	public Long getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Long timestamp) {
		this.timestamp = timestamp;
	}

	// Getter e Setter para status
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}

	// Getter e Setter para error
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}

	// Getter e Setter para message
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

	// Getter e Setter para path
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
}
