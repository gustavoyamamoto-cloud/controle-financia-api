package com.gustavo.controleFinancias.entity;

import java.time.LocalDate;

import com.gustavo.controleFinancias.enums.Tipo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Transacao {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String descricao;
    private double valor;
    private Tipo tipo;
    private boolean pago;
    private LocalDate data;

    /* Contrutor */
    public Transacao(){}

    /* Getters */
    public int getId() {
        return id;
    }
    public String getDescricao() {
        return descricao;
    }
    public double getValor() {
        return valor;
    }
    public Tipo getTipo() {
        return tipo;
    }
    public boolean getPago() {
        return pago;
    }
    public LocalDate getData(){
        return data;
    }

    /* Setters */
    public void setId(int id) {
        if(id <= 0){
            throw new IllegalArgumentException("Id inválido");
        }
        this.id = id;
    }
    public void setDescricao(String descricao) {
        if(descricao == null || descricao.isBlank()){
            throw new IllegalArgumentException("Descrição inválida");
        }
        this.descricao = descricao;
    }
    public void setValor(double valor) {
        if(valor < 0){
            throw new IllegalArgumentException("Valor inválido");
        }
        this.valor = valor;
    }
    public void setTipo(Tipo tipo) {
        if(tipo == null){
            throw new IllegalArgumentException("Tipo inválido");
        }
        this.tipo = tipo;
    }
    public void setPago(boolean pago) {
        this.pago = pago;
    }
    public void setData(LocalDate data){
        this.data = data;
    }

    /* ToString */
    public String toString(){
        return String.format("|Id: %5d |Descrição: %20s |Valor: %8.2f |Tipo: %s |Pago: %b", getId(), getDescricao(), getValor(), getTipo(), getPago());
    }
    
    /* Equals */
    public boolean equals(Object obj){
        if (this == obj) return true;   
	    if (obj ==null) return false;   
	    if (getClass() != obj.getClass()) return false;

        Transacao other = (Transacao)obj;

        return getId() == other.getId();
    }

    /* HashCode */
    public int hashCode(){
        return Integer.hashCode(getId());
    }


}
