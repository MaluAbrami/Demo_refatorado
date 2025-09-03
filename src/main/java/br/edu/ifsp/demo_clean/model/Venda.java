package br.edu.ifsp.demo_clean.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private Cliente comprador;

    @ManyToOne
    private Carro carro;

    private LocalDate data;

    public Venda(){}

    public Venda(Cliente clienteId, Carro carroId){
        this.comprador = clienteId;
        this.carro = carroId;
        this.data = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public Cliente getComprador() {
        return comprador;
    }

    public Carro getCarro() {
        return carro;
    }

    public LocalDate getData() {
        return data;
    }
}