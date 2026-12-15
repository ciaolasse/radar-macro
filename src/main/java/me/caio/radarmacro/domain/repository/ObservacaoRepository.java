package me.caio.radarmacro.domain.repository;

import me.caio.radarmacro.domain.model.Indicador;
import me.caio.radarmacro.domain.model.Observacao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ObservacaoRepository extends JpaRepository<Observacao, Long> {

    List<Observacao> findByIndicadorAndDataBetweenOrderByDataAsc(Indicador indicador, LocalDate inicio, LocalDate fim);

    boolean existsByIndicadorAndData(Indicador indicador, LocalDate data);
}