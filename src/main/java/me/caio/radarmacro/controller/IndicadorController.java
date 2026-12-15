package me.caio.radarmacro.controller;

import jakarta.validation.Valid;
import me.caio.radarmacro.controller.dto.CadastroIndicadorDto;
import me.caio.radarmacro.controller.dto.IndicadorDto;
import me.caio.radarmacro.controller.dto.ObservacaoDto;
import me.caio.radarmacro.controller.dto.ResultadoSincronizacaoDto;
import me.caio.radarmacro.service.IndicadorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/indicadores")
public class IndicadorController {

    private final IndicadorService indicadorService;

    public IndicadorController(IndicadorService indicadorService) {
        this.indicadorService = indicadorService;
    }

    @GetMapping
    public List<IndicadorDto> listar() {
        return indicadorService.findAll().stream().map(IndicadorDto::new).toList();
    }

    @GetMapping("/{id}")
    public IndicadorDto buscar(@PathVariable Long id) {
        return new IndicadorDto(indicadorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<IndicadorDto> cadastrar(@Valid @RequestBody CadastroIndicadorDto dto) {
        var criado = indicadorService.cadastrar(dto.codigoSgs(), dto.nome(), dto.unidade(), dto.categoria());
        URI location = URI.create("/indicadores/" + criado.getId());
        return ResponseEntity.created(location).body(new IndicadorDto(criado));
    }

    @PostMapping("/{id}/sincronizar")
    public ResultadoSincronizacaoDto sincronizar(
            @PathVariable Long id,
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {
        int inseridas = indicadorService.sincronizar(id, inicio, fim);
        return new ResultadoSincronizacaoDto(id, inicio, fim, inseridas);
    }

    @GetMapping("/{id}/observacoes")
    public List<ObservacaoDto> observacoes(
            @PathVariable Long id,
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {
        return indicadorService.observacoes(id, inicio, fim).stream().map(ObservacaoDto::new).toList();
    }
}