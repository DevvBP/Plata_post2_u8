package com.example.banco.controller;

import com.example.banco.query.CuentaQueryService;
import com.example.banco.query.CuentaView;
import com.example.banco.query.MovimientoView;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaQueryController {

    private final CuentaQueryService queryService;

    public CuentaQueryController(CuentaQueryService queryService) {
        this.queryService = queryService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaView> obtenerCuenta(@PathVariable String id) {
        return queryService.obtenerCuenta(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/movimientos")
    public ResponseEntity<List<MovimientoView>> obtenerMovimientos(@PathVariable String id) {
        return ResponseEntity.ok(queryService.obtenerMovimientos(id));
    }
}
