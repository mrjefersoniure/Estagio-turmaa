package com.turmaa.helpdesk.resources;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.turmaa.helpdesk.domain.Tecnico;
import com.turmaa.helpdesk.domain.dtos.TecnicoDTO;
import com.turmaa.helpdesk.service.TecnicoService;

// Controlador REST para a entidade Tecnico
@RestController
@RequestMapping(value = "/tecnicos") // Mapeia as requisições para /tecnicos
public class TecnicoResource {

    @Autowired
    private TecnicoService service; // Injeção do serviço que contém a lógica de negócio para Tecnico

    // Método para buscar um Tecnico pelo seu ID via GET /tecnicos/{id}
    @GetMapping(value = "/{id}")
    public ResponseEntity<TecnicoDTO> findById(@PathVariable Integer id) {
        Tecnico obj = service.findById(id); // Busca o técnico pelo ID
        return ResponseEntity.ok().body(new TecnicoDTO(obj)); // Retorna o DTO com status 200 OK
    }
}
