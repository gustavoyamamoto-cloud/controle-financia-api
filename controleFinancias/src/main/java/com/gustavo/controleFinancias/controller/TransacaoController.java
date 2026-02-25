package com.gustavo.controleFinancias.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gustavo.controleFinancias.dto.TransacaoRequest;
import com.gustavo.controleFinancias.dto.TransacaoResponse;
import com.gustavo.controleFinancias.entity.Transacao;
import com.gustavo.controleFinancias.service.TransacaoService;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private final TransacaoService service;

    /* Contrutor */
    public TransacaoController(TransacaoService service){
        this.service = service;
    }


    //Cadastrar
    @PostMapping
    public TransacaoResponse cadastrar(@RequestBody TransacaoRequest dto){

        Transacao p = service.cadastrar(dto);
        return service.toResponse(p);
    }

    //Listar
    @GetMapping
    public List<TransacaoResponse> listar(){

        return service.listar()
            .stream()
            .map(service::toResponse)
            .toList();
    }

    //Atualizar
    @PutMapping("/{id}")
    public TransacaoResponse atualizar(@PathVariable int id, @RequestBody TransacaoRequest dto){
        
        Transacao p = service.atualizar(id, dto);
        return service.toResponse(p);
    }

    //Deletar
    @DeleteMapping("{id}")
    public void deletar(@PathVariable int id){
        service.deletar(id);
    }


    //verSaldo
    @GetMapping("/saldo")
    public double verSaldo(){
        return service.verSaldo();
    }

    //Pagar
    @PutMapping("/pagar/{id}")
    public TransacaoResponse pagar(@PathVariable int id){
        Transacao p = service.pagar(id);
        return service.toResponse(p);
    }

    //Buscar por data
    @GetMapping("/data/{data}")
    public List<TransacaoResponse> buscarPorData(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data){
        
        List<Transacao> lista = service.buscarData(data);
        return lista.stream()
                .map(service::toResponse)
                .toList();
    }
}
