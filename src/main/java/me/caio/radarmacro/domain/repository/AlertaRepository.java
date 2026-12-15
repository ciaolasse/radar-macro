package me.caio.radarmacro.domain.repository;

import me.caio.radarmacro.domain.model.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
}