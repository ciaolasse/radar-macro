package me.caio.radarmacro.controller.dto;

import java.time.LocalDate;

public record ResultadoSincronizacaoDto(Long indicadorId, LocalDate inicio, LocalDate fim, int inseridas) {
}