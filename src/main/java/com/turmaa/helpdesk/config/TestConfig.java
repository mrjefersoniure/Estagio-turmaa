package com.turmaa.helpdesk.config;

import com.turmaa.helpdesk.service.DBService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Classe de configuração específica para o perfil "test".
 * Serve para executar ações específicas apenas durante os testes.
 */
@Configuration          // Indica que esta é uma classe de configuração do Spring
@Profile("test")        // Só será carregada se o perfil ativo for "test"
public class TestConfig {

    // Injeta o serviço responsável por manipular e popular o banco de dados
    @Autowired
    private DBService dbService;

    /**
     * Método que será executado pelo Spring para popular o banco de dados com dados iniciais de teste.
     * O método é registrado como Bean para ser executado no contexto do Spring.
     */
    @Bean
    public void instanciaDB() {
        this.dbService.instanciaDB(); // Chama o método que insere dados no banco
    }
}
