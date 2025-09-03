package br.edu.ifsp.demo_clean.service;

import br.edu.ifsp.demo_clean.dto.CarroDTO;
import br.edu.ifsp.demo_clean.model.Carro;
import br.edu.ifsp.demo_clean.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {
    private CarroRepository repository;

    public CarroService(CarroRepository repository) {
        this.repository = repository;
    }

    public void adicionarCarro(CarroDTO request) throws IllegalArgumentException{
        if(request.getNome() == null || request.getNome() == ""){
            throw new IllegalArgumentException("Nome é obrigatório");
        }

        if(request.getValor() <= 0){
            throw new IllegalArgumentException("Valor precisa ser maior que zero");
        }

        Carro carro = new Carro(request.getNome(), request.getCor(),request.getValor());

        repository.save(carro);
    }

    public List<Carro> todosCarros(){return repository.findAll();}
}
