package com.turmaa.helpdesk.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.turmaa.helpdesk.service.DBService;

/**
 * Classe de configuração específica para o perfil "dev" (desenvolvimento).
 * Serve para configurar beans e ações que só devem ocorrer durante o desenvolvimento.
 */
@Configuration
@Profile("dev")  // Esta configuração só será ativa quando o perfil "dev" estiver ativo no Spring
public class DevConfig {

    // Injeta o serviço que inicializa o banco de dados (exemplo: criando dados de teste)
    @Autowired
    private DBService dbService;

    // Injeta o valor da propriedade spring.jpa.hibernate.ddl-auto do application.properties
    @Value("${spring.jpa.hibernate.ddl-auto}")
    private String value;

    /**
     * Bean que instancia o banco de dados com dados iniciais,
     * mas apenas se a configuração "spring.jpa.hibernate.ddl-auto" estiver como "create".
     * @return false (por padrão)
     */
    @Bean
    public boolean instanciaDB() {
        // Verifica se a estratégia de criação do banco está configurada para "create"
        if(value.equals("create")) {
            // Chama o método que popula a base de dados com dados iniciais
            this.dbService.instanciaDB();
        }
        
        // Retorna false (não utilizado neste caso, mas necessário para o bean)
        return false;
    }
}
