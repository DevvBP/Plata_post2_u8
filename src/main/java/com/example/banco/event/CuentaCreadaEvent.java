package com.example.banco.event;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class CuentaCreadaEvent extends BaseEvent {
    private String titular;
    private BigDecimal saldoInicial;

    public CuentaCreadaEvent() {
        super(null);
    }

    public CuentaCreadaEvent(String aggregateId, String titular, BigDecimal saldoInicial) {
        super(aggregateId);
        this.titular = titular;
        this.saldoInicial = saldoInicial;
    }
}
