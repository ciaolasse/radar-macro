package me.caio.radarmacro.controller.dto;

import me.caio.radarmacro.domain.model.Observacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ObservacaoDto(LocalDate data, BigDecimal valor) {

    public ObservacaoDto(Observacao model) {
        this(model.getData(), model.getValor());
    }
}