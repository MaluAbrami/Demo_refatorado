package br.edu.ifsp.demo_clean.dto;

import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class VendaDTO {
    private int clienteId;
    private int carroId;

    public VendaDTO() {}

    public int getClienteId() { return this.clienteId; }

    public int getCarroId() { return this.carroId; }
}
