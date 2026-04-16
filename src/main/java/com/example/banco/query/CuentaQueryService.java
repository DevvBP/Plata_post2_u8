package com.example.banco.query;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaQueryService {

    private final CuentaViewRepository cuentaViewRepository;
    private final MovimientoViewRepository movimientoViewRepository;

    public CuentaQueryService(CuentaViewRepository cuentaViewRepository, MovimientoViewRepository movimientoViewRepository) {
        this.cuentaViewRepository = cuentaViewRepository;
        this.movimientoViewRepository = movimientoViewRepository;
    }

    public Optional<CuentaView> obtenerCuenta(String id) {
        return cuentaViewRepository.findById(id);
    }

    public List<MovimientoView> obtenerMovimientos(String cuentaId) {
        return movimientoViewRepository.findByCuentaIdOrderByFechaDesc(cuentaId);
    }
}
