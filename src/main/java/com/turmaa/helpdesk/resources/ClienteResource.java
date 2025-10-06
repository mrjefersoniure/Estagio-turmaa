package com.turmaa.helpdesk.resources;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.turmaa.helpdesk.domain.Cliente;
import com.turmaa.helpdesk.service.ClienteService;

// Controlador REST para a entidade Cliente
@RestController
@RequestMapping(value = "/clientes") // Mapeia as requisições para /clientes
public class ClienteResource {

    @Autowired
    private ClienteService service; // Injeção do serviço que contém a lógica de negócio para Cliente

    // Método para buscar um Cliente pelo seu ID via GET /clientes/{id}
    @GetMapping(value = "/{id}")
    public ResponseEntity<Cliente> findById(@PathVariable Integer id) {
        Cliente obj = service.findById(id); // Busca o cliente pelo ID
        return ResponseEntity.ok().body(obj); // Retorna o cliente com status 200 OK
    }

    // Método para buscar todos os Clientes via GET /clientes
    @GetMapping
    public ResponseEntity<List<Cliente>> findAll() {
        List<Cliente> list = service.findAll(); // Busca todos os clientes
        return ResponseEntity.ok().body(list); // Retorna a lista com status 200 OK
    }
}
