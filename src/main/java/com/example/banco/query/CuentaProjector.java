package com.example.banco.query;

import com.example.banco.event.CuentaCreadaEvent;
import com.example.banco.event.DineroDepositadoEvent;
import com.example.banco.event.DineroRetiradoEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CuentaProjector {

    private final CuentaViewRepository cuentaViewRepository;
    private final MovimientoViewRepository movimientoViewRepository;

    public CuentaProjector(CuentaViewRepository cuentaViewRepository, MovimientoViewRepository movimientoViewRepository) {
        this.cuentaViewRepository = cuentaViewRepository;
        this.movimientoViewRepository = movimientoViewRepository;
    }

    @EventListener
    public void on(CuentaCreadaEvent event) {
        CuentaView cuentaView = new CuentaView(
                event.getAggregateId(),
                event.getTitular(),
                event.getSaldoInicial()
        );
        cuentaViewRepository.save(cuentaView);

        MovimientoView movimientoView = new MovimientoView(
                null,
                event.getAggregateId(),
                "APERTURA",
                event.getSaldoInicial(),
                event.getTimestamp()
        );
        movimientoViewRepository.save(movimientoView);
    }

    @EventListener
    public void on(DineroDepositadoEvent event) {
        Optional<CuentaView> cuentaOpt = cuentaViewRepository.findById(event.getAggregateId());
        if (cuentaOpt.isPresent()) {
            CuentaView cuentaView = cuentaOpt.get();
            cuentaView.setSaldo(cuentaView.getSaldo().add(event.getMonto()));
            cuentaViewRepository.save(cuentaView);

            MovimientoView movimientoView = new MovimientoView(
                    null,
                    event.getAggregateId(),
                    "DEPOSITO",
                    event.getMonto(),
                    event.getTimestamp()
            );
            movimientoViewRepository.save(movimientoView);
        }
    }

    @EventListener
    public void on(DineroRetiradoEvent event) {
        Optional<CuentaView> cuentaOpt = cuentaViewRepository.findById(event.getAggregateId());
        if (cuentaOpt.isPresent()) {
            CuentaView cuentaView = cuentaOpt.get();
            cuentaView.setSaldo(cuentaView.getSaldo().subtract(event.getMonto()));
            cuentaViewRepository.save(cuentaView);

            MovimientoView movimientoView = new MovimientoView(
                    null,
                    event.getAggregateId(),
                    "RETIRO",
                    event.getMonto(),
                    event.getTimestamp()
            );
            movimientoViewRepository.save(movimientoView);
        }
    }
}
