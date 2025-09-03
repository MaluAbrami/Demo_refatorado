package br.edu.ifsp.demo_clean.controller;

import br.edu.ifsp.demo_clean.dto.ClienteDTO;
import br.edu.ifsp.demo_clean.model.Cliente;
import br.edu.ifsp.demo_clean.service.ClienteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.xml.transform.Result;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cliente")
@Tag(name = "Cliente ", description = "Responsável por controlar as replicações da tabela de clientes")
public class ClienteController {
    ClienteService service;

    public ClienteController(ClienteService service){ this.service = service; }

    @PostMapping()
    public ResponseEntity<?> adicionarCliente(@RequestBody ClienteDTO request){
        try {
            service.adicionarCliente(request);

            return ResponseEntity.created(null).build();
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping()
    public ResponseEntity<List<Cliente>> TodosClientes(){
        List<Cliente> clientes = service.todosClientes();
        return ResponseEntity.ok(clientes);
    }
}
