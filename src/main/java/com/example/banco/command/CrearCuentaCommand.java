package com.example.banco.command;

import java.math.BigDecimal;

public record CrearCuentaCommand(String titular, BigDecimal saldoInicial) {
}
