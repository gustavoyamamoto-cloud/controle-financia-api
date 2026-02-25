package com.gustavo.controleFinancias.dto;

import java.time.LocalDate;

import com.gustavo.controleFinancias.enums.Tipo;

public class TransacaoRequest {
    
    private String descricao;
    private double valor;
    private Tipo tipo;
    private boolean pago;
    private LocalDate data;


    /* Contrutor */
    public TransacaoRequest() {}

    /* Getters e Setters */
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
    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data) {
        this.data = data;
    }
    
}
