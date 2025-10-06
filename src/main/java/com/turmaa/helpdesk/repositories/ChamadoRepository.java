package com.turmaa.helpdesk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.turmaa.helpdesk.domain.Chamado;

/**
 * Repositório JPA para a entidade Chamado.
 * 
 * Estende JpaRepository, o que fornece métodos prontos para operações CRUD,
 * paginação e ordenação. O tipo da entidade é Chamado e o tipo da chave primária é Integer.
 */

public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {
	
}
