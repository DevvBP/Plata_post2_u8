package com.example.banco.command;

import java.math.BigDecimal;

public record RetirarDineroCommand(String cuentaId, BigDecimal monto) {
}
