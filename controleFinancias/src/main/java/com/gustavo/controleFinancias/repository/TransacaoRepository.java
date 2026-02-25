package com.gustavo.controleFinancias.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gustavo.controleFinancias.entity.Transacao;
import com.gustavo.controleFinancias.enums.Tipo;

public interface TransacaoRepository extends JpaRepository<Transacao, Integer> {
    
    List<Transacao> findByTipo(Tipo tipo);
    List<Transacao> findByData(LocalDate data);
}
