package br.edu.ifsp.demo_clean.service;

import br.edu.ifsp.demo_clean.dto.VendaDTO;
import br.edu.ifsp.demo_clean.model.Carro;
import br.edu.ifsp.demo_clean.model.Cliente;
import br.edu.ifsp.demo_clean.repository.CarroRepository;
import br.edu.ifsp.demo_clean.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import br.edu.ifsp.demo_clean.model.Venda;
import br.edu.ifsp.demo_clean.repository.VendaRepository;

import java.util.*;

@Service
public class VendaService {

    private VendaRepository vendaRepository;
    private ClienteRepository clienteRepository;
    private CarroRepository carroRepository;

    public VendaService(VendaRepository repository, ClienteRepository clienteRepository, CarroRepository carroRepository) {
        this.vendaRepository = repository;
        this.clienteRepository = clienteRepository;
        this.carroRepository = carroRepository;
    }

    public void adicionarVenda(VendaDTO request) throws Exception {
        if(request.getCarroId() <= 0 || request.getClienteId() <= 0) {
            throw new IllegalArgumentException("Valores de id inválidos");
        }

        Cliente clienteExiste = clienteRepository.getReferenceById(request.getClienteId());
        if(clienteExiste == null){ throw new Exception("Cliente informado não existe"); }

        Carro carroExiste = carroRepository.getReferenceById(request.getCarroId());
        if(carroExiste == null){ throw new Exception("Carro informado não existe"); }

        Venda venda = new Venda(clienteExiste, carroExiste);
        vendaRepository.save(venda);
    }

    public List<Venda> todasVendas(){return vendaRepository.findAll();}
}
