package com.example.banco.event;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class DineroDepositadoEvent extends BaseEvent {
    private BigDecimal monto;

    public DineroDepositadoEvent() {
        super(null);
    }

    public DineroDepositadoEvent(String aggregateId, BigDecimal monto) {
        super(aggregateId);
        this.monto = monto;
    }
}
