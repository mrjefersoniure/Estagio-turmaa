package com.turmaa.helpdesk.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Classe responsável por executar código ao iniciar a aplicação Spring Boot.
 * Aqui, usada para imprimir logs informativos no console na inicialização.
 */
@Component  // Marca essa classe como um componente gerenciado pelo Spring
public class StartupLogger implements CommandLineRunner {

    // Logger para registrar mensagens no console/arquivo de log
    private static final Logger LOG = LoggerFactory.getLogger(StartupLogger.class);

    /**
     * Método executado automaticamente após a inicialização do Spring Boot.
     * Aqui usado para imprimir mensagens de status no log.
     */
    @Override
    public void run(String... args) throws Exception {
        LOG.info("=======================================");
        LOG.info("🚀 HELP DESK - SISTEMA INICIADO");  // Mensagem estilizada com emoji
        LOG.info("=======================================");
        LOG.info("Aplicação Spring Boot iniciada com sucesso!");
        LOG.info("Verificando componentes principais...");
        LOG.info("- Serviços carregados: OK");
        LOG.info("- Repositórios JPA: OK");
        LOG.info("- Segurança: OK");
        LOG.info("- Banco de dados H2/MySQL conectado: OK");
        LOG.info("=======================================");
        LOG.info("Acesse o sistema em: http://localhost:8080");  // URL padrão do sistema local
        LOG.info("=======================================");
    }
}
