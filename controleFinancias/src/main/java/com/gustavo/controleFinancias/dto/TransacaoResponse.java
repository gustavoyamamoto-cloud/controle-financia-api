package com.gustavo.controleFinancias.dto;

import java.time.LocalDate;

import com.gustavo.controleFinancias.enums.Tipo;

public class TransacaoResponse {
    
    private int id;
    private String descricao;
    private double valor;
    private Tipo tipo;
    private boolean pago;
    private LocalDate data;
    
    

    

    /* Construtor */
    public TransacaoResponse(int id, String descricao, double valor, Tipo tipo, boolean pago, LocalDate data) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.pago = pago;
        this.data = data;
    }

    /* Getters e Setters */
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public Tipo getTipo() {
        return tipo;
    }
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
    public boolean getPago() {
        return pago;
    }
    public void setPago(boolean pago) {
        this.pago = pago;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }
    public LocalDate getData() {
        return data;
    }
    
}
