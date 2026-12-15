package me.caio.radarmacro.controller.dto;

import me.caio.radarmacro.domain.model.Categoria;
import me.caio.radarmacro.domain.model.Indicador;

import java.math.BigDecimal;

public record IndicadorDto(
        Long id,
        Integer codigoSgs,
        String nome,
        String unidade,
        BigDecimal limiarAlerta,
        Categoria categoria) {

    public IndicadorDto(Indicador model) {
        this(model.getId(), model.getCodigoSgs(), model.getNome(),
                model.getUnidade(), model.getLimiarAlerta(), model.getCategoria());
    }
}