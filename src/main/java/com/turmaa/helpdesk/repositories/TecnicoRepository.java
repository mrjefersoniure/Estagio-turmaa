package com.turmaa.helpdesk.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.turmaa.helpdesk.domain.Tecnico;

/**
 * Repositório JPA para a entidade Tecnico.
 * 
 * Estende JpaRepository para fornecer operações CRUD básicas.
 * Inclui métodos customizados para buscar Tecnico por CPF e por Email,
 * retornando Optional para tratar possíveis ausências de dados.
 */
public interface TecnicoRepository extends JpaRepository<Tecnico, Integer> {

    /**
     * Busca um Tecnico pelo CPF.
     * @param cpf - CPF do tecnico
     * @return Optional contendo o Tecnico, caso encontrado
     */
    Optional<Tecnico> findByCpf(String cpf);

    /**
     * Busca um Tecnico pelo Email.
     * @param email - Email do tecnico
     * @return Optional contendo o Tecnico, caso encontrado
     */
    Optional<Tecnico> findByEmail(String email);
}
