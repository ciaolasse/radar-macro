package me.caio.radarmacro.domain.repository;

import me.caio.radarmacro.domain.model.Investidor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvestidorRepository extends JpaRepository<Investidor, Long> {
}