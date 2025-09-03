package br.edu.ifsp.demo_clean.service;

import br.edu.ifsp.demo_clean.dto.ClienteDTO;
import br.edu.ifsp.demo_clean.model.Cliente;
import br.edu.ifsp.demo_clean.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private ClienteRepository repository;

    public ClienteService(ClienteRepository repository){
        this.repository = repository;
    }

    public void adicionarCliente(ClienteDTO request) throws IllegalArgumentException{
        if(request.getNome() == null || request.getNome() == ""){
            throw new IllegalArgumentException("Nome é obrigatório");
        }

        Cliente novoCliente = new Cliente(request.getNome());
        repository.save(novoCliente);
    }

    public List<Cliente> todosClientes(){ return repository.findAll(); }
}
