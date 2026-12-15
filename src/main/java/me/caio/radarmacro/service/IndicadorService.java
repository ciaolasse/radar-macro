package me.caio.radarmacro.service;

import me.caio.radarmacro.domain.model.Categoria;
import me.caio.radarmacro.domain.model.Indicador;
import me.caio.radarmacro.domain.model.Observacao;

import java.time.LocalDate;
import java.util.List;

public interface IndicadorService {

    List<Indicador> findAll();

    Indicador findById(Long id);

    Indicador cadastrar(Integer codigoSgs, String nome, String unidade, Categoria categoria);

    /** Busca no BCB e grava apenas as datas que ainda não existem. Retorna quantas foram inseridas. */
    int sincronizar(Long indicadorId, LocalDate inicio, LocalDate fim);

    List<Observacao> observacoes(Long indicadorId, LocalDate inicio, LocalDate fim);
}