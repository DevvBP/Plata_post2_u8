package com.example.banco.event;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class DineroRetiradoEvent extends BaseEvent {
    private BigDecimal monto;

    public DineroRetiradoEvent() {
        super(null);
    }

    public DineroRetiradoEvent(String aggregateId, BigDecimal monto) {
        super(aggregateId);
        this.monto = monto;
    }
}
