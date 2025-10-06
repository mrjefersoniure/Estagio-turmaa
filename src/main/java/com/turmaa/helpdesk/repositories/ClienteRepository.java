package com.turmaa.helpdesk.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turmaa.helpdesk.domain.Cliente;

/**
 * Repositório JPA para a entidade Cliente.
 * 
 * Estende JpaRepository para fornecer operações CRUD básicas.
 * Inclui métodos customizados para buscar Cliente por CPF e por Email,
 * retornando Optional para tratar possíveis ausências de dados.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    /**
     * Busca um Cliente pelo CPF.
     * @param cpf - CPF do cliente
     * @return Optional contendo o Cliente, caso encontrado
     */
    Optional<Cliente> findByCpf(String cpf);

    /**
     * Busca um Cliente pelo Email.
     * @param email - Email do cliente
     * @return Optional contendo o Cliente, caso encontrado
     */
    Optional<Cliente> findByEmail(String email);
}
