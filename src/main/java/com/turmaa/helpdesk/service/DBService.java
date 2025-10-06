package com.turmaa.helpdesk.service;

import com.turmaa.helpdesk.domain.Cliente;
import com.turmaa.helpdesk.domain.Tecnico;
import com.turmaa.helpdesk.domain.Chamado;
import com.turmaa.helpdesk.domain.enums.Perfil;
import com.turmaa.helpdesk.domain.enums.Prioridade;
import com.turmaa.helpdesk.domain.enums.Status;
import com.turmaa.helpdesk.repositories.ClienteRepository;
import com.turmaa.helpdesk.repositories.TecnicoRepository;
import com.turmaa.helpdesk.repositories.ChamadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Arrays;

@Service
public class DBService {

    @Autowired
    private TecnicoRepository tecnicoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ChamadoRepository chamadoRepository;

    @Autowired
    private BCryptPasswordEncoder encoder; // Para criptografar senhas

    public void instanciaDB() {
        // Técnico com senha criptografada
        Tecnico tec1 = new Tecnico(
                null,
                "Bruno Mars",
                "76045777993",
                "bruninhobr@mail.com",
                encoder.encode("1234") // Senha criptografada
        );
        tec1.addPerfil(Perfil.ADMIN);

        // Cliente com senha criptografada
        Cliente cli1 = new Cliente(
                null,
                "Flora",
                "79511744013",
                "Flora@mail.com",
                encoder.encode("123")
        );
        cli1.addPerfil(Perfil.CLIENTE);

        // Chamado associado ao técnico e cliente
        Chamado ch1 = new Chamado(
                null,
                Prioridade.MEDIA,
                Status.ANDAMENTO,
                "Chamado 01",
                "Primeiro chamado",
                tec1,
                cli1
        );

        // Salva todos no banco
        tecnicoRepository.saveAll(Arrays.asList(tec1));
        clienteRepository.saveAll(Arrays.asList(cli1));
        chamadoRepository.saveAll(Arrays.asList(ch1));
    }
}
