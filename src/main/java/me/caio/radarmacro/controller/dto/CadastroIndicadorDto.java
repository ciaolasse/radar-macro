package me.caio.radarmacro.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import me.caio.radarmacro.domain.model.Categoria;

public record CadastroIndicadorDto(
        @NotNull(message = "O código SGS é obrigatório.")
        Integer codigoSgs,

        @NotBlank(message = "O nome é obrigatório.")
        String nome,

        String unidade,

        @NotNull(message = "A categoria é obrigatória.")
        Categoria categoria) {
}