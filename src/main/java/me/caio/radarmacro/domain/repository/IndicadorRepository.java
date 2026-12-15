package me.caio.radarmacro.domain.repository;

import me.caio.radarmacro.domain.model.Indicador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface IndicadorRepository extends JpaRepository<Indicador, Long> {

    Optional<Indicador> findByCodigoSgs(Integer codigoSgs);
}