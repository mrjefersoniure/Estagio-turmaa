package com.seuprojeto.helpdesk;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.seuprojeto.helpdesk.domain.Cliente;
import com.seuprojeto.helpdesk.domain.Tecnico;
import com.seuprojeto.helpdesk.domain.Chamado;
import com.seuprojeto.helpdesk.repositories.ClienteRepository;
import com.seuprojeto.helpdesk.repositories.TecnicoRepository;
import com.seuprojeto.helpdesk.repositories.ChamadoRepository;

@SpringBootApplication
public class HelpdeskApplication implements CommandLineRunner {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private TecnicoRepository tecnicoRepository;

    @Autowired
    private ChamadoRepository chamadoRepository;

    public static void main(String[] args) {
        SpringApplication.run(HelpdeskApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Criando um Cliente
        Cliente cli1 = new Cliente(null, "João Pereira", "joao@gmail.com");
        Cliente cli2 = new Cliente(null, "Maria Souza", "maria@gmail.com");

        // Criando um Técnico
        Tecnico tec1 = new Tecnico(null, "Carlos Silva", "carlos@gmail.com");

        // Criando um Chamado
        Chamado ch1 = new Chamado(null, "Problema no computador", "PC não liga", cli1, tec1);

        // Salvando no banco
        clienteRepository.save(cli1);
        clienteRepository.save(cli2);
        tecnicoRepository.save(tec1);
        chamadoRepository.save(ch1);
    }
}
