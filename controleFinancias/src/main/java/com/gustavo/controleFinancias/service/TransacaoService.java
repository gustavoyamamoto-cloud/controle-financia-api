package com.gustavo.controleFinancias.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gustavo.controleFinancias.dto.TransacaoRequest;
import com.gustavo.controleFinancias.dto.TransacaoResponse;
import com.gustavo.controleFinancias.entity.Transacao;
import com.gustavo.controleFinancias.enums.Tipo;
import com.gustavo.controleFinancias.exception.TransacaoNaoEncontradaException;
import com.gustavo.controleFinancias.repository.TransacaoRepository;

@Service
public class TransacaoService {

    private final TransacaoRepository repository;

    /* Construtor */
    public TransacaoService(TransacaoRepository repository){
        this.repository = repository;
    }

    /* ToEntity */
    public Transacao toEntity(TransacaoRequest dto){
        
        Transacao p = new Transacao();
        p.setDescricao(dto.getDescricao());
        p.setValor(dto.getValor());
        p.setTipo(dto.getTipo());
        p.setPago(dto.getPago());
        p.setData(dto.getData());
        return p;
    }

    /* ToResponse */
    public TransacaoResponse toResponse(Transacao p){

        return new TransacaoResponse(
            p.getId(),
            p.getDescricao(),
            p.getValor(),
            p.getTipo(),
            p.getPago(),
            p.getData()
  );
    }


    //Cadastrar 
    public Transacao cadastrar(TransacaoRequest dto){

        Transacao p = toEntity(dto);
        return repository.save(p);
    }

    //Listar
    public List<Transacao> listar(){
        return repository.findAll();
    }

    //Atualizar
    public Transacao atualizar(int id, TransacaoRequest dto){
        
        Transacao p = repository.findById(id)
        .orElseThrow(() -> new TransacaoNaoEncontradaException("Id não encontrado"));

        p.setDescricao(dto.getDescricao());
        p.setValor(dto.getValor());
        p.setTipo(dto.getTipo());
        p.setPago(dto.getPago());
        p.setData(dto.getData());
        return repository.save(p);
    }

    //Deletar
    public void deletar(int id){
        if(!repository.existsById(id)){
            throw new TransacaoNaoEncontradaException("Id não encontrado");
        }
        repository.deleteById(id);
    }

    //Ver Saldo
    public double verSaldo(){

        double saldo = 0;

        for(Transacao p : repository.findAll()){
            
            if(!p.getPago()){
                continue; // ignora não pagos
            }

            if(p.getTipo() == Tipo.DESPESA){
                saldo -= p.getValor();
            } 
            else if(p.getTipo() == Tipo.RECEITA){
                saldo += p.getValor();
            }
        }
        return saldo;
    }

    //Marcar como pago
    public Transacao pagar(int id){

        Transacao p = repository.findById(id)
        .orElseThrow(() -> new TransacaoNaoEncontradaException("Id não encontrado"));
    
        p.setPago(true);
        repository.save(p);
        return p;
    }

    //Buscar por data
    public List<Transacao> buscarData(LocalDate data){
        return repository.findByData(data);
    }

    
}
