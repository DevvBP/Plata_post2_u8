package com.example.banco.query;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimientoViewRepository extends JpaRepository<MovimientoView, Long> {
    List<MovimientoView> findByCuentaIdOrderByFechaDesc(String cuentaId);
}
