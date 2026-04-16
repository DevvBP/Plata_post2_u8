package com.example.banco.command;

import java.math.BigDecimal;

public record DepositarDineroCommand(String cuentaId, BigDecimal monto) {
}
