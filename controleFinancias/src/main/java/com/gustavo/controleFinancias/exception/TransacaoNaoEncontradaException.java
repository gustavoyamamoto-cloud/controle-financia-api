package com.gustavo.controleFinancias.exception;

public class TransacaoNaoEncontradaException extends RuntimeException{
    
    public TransacaoNaoEncontradaException(String msg){
        super(msg);
    }
}
