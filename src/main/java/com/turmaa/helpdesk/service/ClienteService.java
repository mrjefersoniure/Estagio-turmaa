package com.turmaa.helpdesk.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turmaa.helpdesk.domain.Cliente;
import com.turmaa.helpdesk.repositories.ClienteRepository;
import com.turmaa.helpdesk.service.exceptions.ObjectNotFoundException;

/**
 * Classe de serviço responsável pela lógica de negócio relacionada à entidade Cliente.
 */
@Service // Indica que essa classe é um componente de serviço gerenciado pelo Spring
public class ClienteService {

    // Injeta automaticamente uma instância de ClienteRepository
    @Autowired
    private ClienteRepository repository;

    /**
     * Busca um cliente pelo seu ID.
     *
     * @param id ID do cliente a ser buscado
     * @return Cliente encontrado
     * @throws ObjectNotFoundException se o cliente não for encontrado
     */
    public Cliente findById(Integer id) {
        // Usa Optional para evitar NullPointerException
        Optional<Cliente> obj = repository.findById(id);

        // Retorna o objeto se encontrado, senão lança exceção personalizada
        return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado! ID: " + id));
    }

    /**
     * Retorna uma lista com todos os clientes cadastrados no sistema.
     *
     * @return Lista de clientes
     */
    public List<Cliente> findAll() {
        return repository.findAll(); // Busca todos os clientes no banco de dados
    }
}
