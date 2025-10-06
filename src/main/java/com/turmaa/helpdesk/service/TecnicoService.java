package com.turmaa.helpdesk.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.turmaa.helpdesk.domain.Tecnico;
import com.turmaa.helpdesk.domain.dtos.TecnicoDTO;
import com.turmaa.helpdesk.repositories.TecnicoRepository;
import com.turmaa.helpdesk.service.exceptions.ObjectNotFoundException;

@Service // Indica que essa classe é um serviço gerenciado pelo Spring
public class TecnicoService {

    @Autowired
    private TecnicoRepository repository; // Repositório para operações de banco de dados com Tecnico

    @Autowired
    private BCryptPasswordEncoder encoder; // Encoder para criptografar a senha

    /**
     * Busca um técnico pelo ID.
     * Caso não encontre, lança exceção personalizada ObjectNotFoundException.
     * 
     * @param id ID do técnico
     * @return objeto Tecnico encontrado
     */
    public Tecnico findById(Integer id) {
        Optional<Tecnico> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! id: " + id));
    }

    /**
     * Cria um novo técnico a partir de um DTO.
     * Define o ID como null para garantir que será uma nova entidade,
     * e criptografa a senha antes de salvar.
     * 
     * @param objDTO dados do técnico a serem cadastrados
     * @return o técnico recém-criado persistido no banco
     */
    public Tecnico create(TecnicoDTO objDTO) {
        objDTO.setId(null); // Garante que o ID será gerado pelo banco (inserção)
        objDTO.setSenha(encoder.encode(objDTO.getSenha())); // Criptografa a senha com BCrypt

        Tecnico novo = new Tecnico(objDTO); // Converte DTO para entidade
        return repository.save(novo); // Salva no banco e retorna o objeto persistido
    }
}
