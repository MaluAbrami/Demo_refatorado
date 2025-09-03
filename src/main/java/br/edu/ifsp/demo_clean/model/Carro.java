package br.edu.ifsp.demo_clean.model;

import jakarta.persistence.*;

@Entity
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String cor;
    @Column(nullable = false)
    private double valor;

    public Carro(){}

    public Carro(String nome, String cor, double valor){
        this.nome = nome;
        this.cor = cor;
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    public double getValor() {
        return valor;
    }
}

