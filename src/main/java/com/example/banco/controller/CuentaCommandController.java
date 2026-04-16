package com.example.banco.controller;

import com.example.banco.command.CrearCuentaCommand;
import com.example.banco.command.CuentaCommandService;
import com.example.banco.command.DepositarDineroCommand;
import com.example.banco.command.RetirarDineroCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaCommandController {

    private final CuentaCommandService commandService;

    public CuentaCommandController(CuentaCommandService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    public ResponseEntity<String> crearCuenta(@RequestBody CrearCuentaRequest request) {
        String id = commandService.crearCuenta(new CrearCuentaCommand(request.titular(), request.saldoInicial()));
        return new ResponseEntity<>(id, HttpStatus.CREATED);
    }

    @PostMapping("/{id}/depositar")
    public ResponseEntity<Void> depositarDinero(@PathVariable String id, @RequestBody MontoRequest request) {
        commandService.depositarDinero(new DepositarDineroCommand(id, request.monto()));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/retirar")
    public ResponseEntity<Void> retirarDinero(@PathVariable String id, @RequestBody MontoRequest request) {
        commandService.retirarDinero(new RetirarDineroCommand(id, request.monto()));
        return ResponseEntity.ok().build();
    }

    public record CrearCuentaRequest(String titular, BigDecimal saldoInicial) {}
    public record MontoRequest(BigDecimal monto) {}
}
