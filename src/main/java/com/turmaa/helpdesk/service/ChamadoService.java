package com.turmaa.helpdesk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turmaa.helpdesk.domain.Chamado;
import com.turmaa.helpdesk.repositories.ChamadoRepository;
import com.turmaa.helpdesk.service.exceptions.ObjectNotFoundException;

/**
 * Serviço responsável pela lógica de negócio relacionada aos Chamados.
 */
@Service
public class ChamadoService {

    // Injeta automaticamente uma instância do repositório de Chamado
    @Autowired
    private ChamadoRepository repository;

    /**
     * Busca um chamado pelo seu ID.
     *
     * @param id ID do chamado
     * @return Chamado encontrado
     * @throws ObjectNotFoundException se o chamado não for encontrado
     */
    public Chamado findById(Integer id) {
        Optional<Chamado> obj = repository.findById(id);
        
        // Se o chamado não for encontrado, lança exceção personalizada
        return obj.orElseThrow(() -> new ObjectNotFoundException("Chamado não encontrado! ID: " + id));
    }

    /**
     * Retorna todos os chamados cadastrados no sistema.
     *
     * @return Lista de chamados
     */
    public List<Chamado> findAll() {
        return repository.findAll();
    }
}
