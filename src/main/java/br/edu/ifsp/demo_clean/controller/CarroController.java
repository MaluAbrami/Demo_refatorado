package br.edu.ifsp.demo_clean.controller;

import br.edu.ifsp.demo_clean.dto.CarroDTO;
import br.edu.ifsp.demo_clean.model.Carro;
import br.edu.ifsp.demo_clean.service.CarroService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carro")
@Tag(name = "Carros ", description = "Responsável por controlar as replicações da tabela de carros")
public class CarroController {
    CarroService service;

    public CarroController(CarroService service){ this.service = service;}

    @PostMapping
    public ResponseEntity<?> adicionarCarro(@RequestBody CarroDTO request) {
        try {
            service.adicionarCarro(request);

            return ResponseEntity.created(null).build();
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Carro>> todosCarros(){
        List<Carro> carros = service.todosCarros();

        return ResponseEntity.ok(carros);
    }
}
