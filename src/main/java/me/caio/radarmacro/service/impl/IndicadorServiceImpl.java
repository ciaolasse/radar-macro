package me.caio.radarmacro.service.impl;

import me.caio.radarmacro.domain.model.Categoria;
import me.caio.radarmacro.domain.model.Indicador;
import me.caio.radarmacro.domain.model.Observacao;
import me.caio.radarmacro.domain.repository.IndicadorRepository;
import me.caio.radarmacro.domain.repository.ObservacaoRepository;
import me.caio.radarmacro.integration.bcb.BcbSgsClient;
import me.caio.radarmacro.service.IndicadorService;
import me.caio.radarmacro.service.exception.BusinessException;
import me.caio.radarmacro.service.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class IndicadorServiceImpl implements IndicadorService {

    private final IndicadorRepository indicadorRepository;
    private final ObservacaoRepository observacaoRepository;
    private final BcbSgsClient bcbSgsClient;

    public IndicadorServiceImpl(IndicadorRepository indicadorRepository,
                                ObservacaoRepository observacaoRepository,
                                BcbSgsClient bcbSgsClient) {
        this.indicadorRepository = indicadorRepository;
        this.observacaoRepository = observacaoRepository;
        this.bcbSgsClient = bcbSgsClient;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Indicador> findAll() {
        return indicadorRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Indicador findById(Long id) {
        return indicadorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Indicador " + id + " não encontrado."));
    }

    @Override
    @Transactional
    public Indicador cadastrar(Integer codigoSgs, String nome, String unidade, Categoria categoria) {
        if (codigoSgs == null) {
            throw new BusinessException("O código SGS é obrigatório.");
        }
        if (indicadorRepository.findByCodigoSgs(codigoSgs).isPresent()) {
            throw new BusinessException("Já existe um indicador com o código SGS " + codigoSgs + ".");
        }
        Indicador indicador = new Indicador();
        indicador.setCodigoSgs(codigoSgs);
        indicador.setNome(nome);
        indicador.setUnidade(unidade);
        indicador.setCategoria(categoria);
        return indicadorRepository.save(indicador);
    }

    @Override
    @Transactional
    public int sincronizar(Long indicadorId, LocalDate inicio, LocalDate fim) {
        if (inicio.isAfter(fim)) {
            throw new BusinessException("A data inicial não pode ser posterior à data final.");
        }
        Indicador indicador = findById(indicadorId);

        List<Observacao> recebidas = bcbSgsClient.buscar(indicador, inicio, fim);

        int inseridas = 0;
        for (Observacao obs : recebidas) {
            if (!observacaoRepository.existsByIndicadorAndData(indicador, obs.getData())) {
                observacaoRepository.save(obs);
                inseridas++;
            }
        }
        return inseridas;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Observacao> observacoes(Long indicadorId, LocalDate inicio, LocalDate fim) {
        Indicador indicador = findById(indicadorId);
        return observacaoRepository.findByIndicadorAndDataBetweenOrderByDataAsc(indicador, inicio, fim);
    }
}