package br.edu.ifsp.demo_clean.controller;

import br.edu.ifsp.demo_clean.dto.VendaDTO;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.ifsp.demo_clean.model.Venda;
import br.edu.ifsp.demo_clean.service.VendaService;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.*;

@RestController
@RequestMapping("/venda")
@Tag(name = "Vendas ", description = "Responsável por controlar as replicações da tabela de vendas")

public class VendaController {

    private VendaService service;

    public VendaController(VendaService service){ this.service = service; }

    @PostMapping()
    public ResponseEntity<?> adicionarVenda(@RequestBody VendaDTO request) throws Exception {
        try {
            service.adicionarVenda(request);
            return ResponseEntity.created(null).build();
        } catch (Exception e)
        {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping()
    public ResponseEntity<List<Venda>> todasVendas(){
        List<Venda> vendas = service.todasVendas();

        return ResponseEntity.ok(vendas);
    }
}