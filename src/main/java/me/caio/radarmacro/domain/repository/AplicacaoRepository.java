package me.caio.radarmacro.domain.repository;

import me.caio.radarmacro.domain.model.Aplicacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AplicacaoRepository extends JpaRepository<Aplicacao, Long> {
}