package com.turmaa.helpdesk.resources;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.turmaa.helpdesk.domain.Chamado;
import com.turmaa.helpdesk.service.ChamadoService;

// Controlador REST para a entidade Chamado
@RestController
@RequestMapping(value = "/chamados") // Mapeia todas as requisições para /chamados
public class ChamadoResource {

    @Autowired
    private ChamadoService service; // Injeção do serviço responsável pela lógica de negócio de Chamado

    // Método para buscar um Chamado pelo seu ID via GET /chamados/{id}
    @GetMapping(value = "/{id}")
    public ResponseEntity<Chamado> findById(@PathVariable Integer id) {
        Chamado obj = service.findById(id); // Busca o objeto pelo ID
        return ResponseEntity.ok().body(obj); // Retorna o objeto com status 200 OK
    }

    // Método para listar todos os Chamados via GET /chamados
    @GetMapping
    public ResponseEntity<List<Chamado>> findAll() {
        List<Chamado> list = service.findAll(); // Busca todos os chamados
        return ResponseEntity.ok().body(list); // Retorna a lista com status 200 OK
    }
}
