package com.example.banco.command;

import com.example.banco.event.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CuentaCommandService {

    private final EventStoreRepository eventStoreRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

    public CuentaCommandService(EventStoreRepository eventStoreRepository, 
                                ApplicationEventPublisher eventPublisher) {
        this.eventStoreRepository = eventStoreRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public String crearCuenta(CrearCuentaCommand command) {
        String aggregateId = UUID.randomUUID().toString();
        CuentaCreadaEvent event = new CuentaCreadaEvent(aggregateId, command.titular(), command.saldoInicial());
        
        guardarYPublicarEvento(aggregateId, "CuentaCreadaEvent", event);
        return aggregateId;
    }

    @Transactional
    public void depositarDinero(DepositarDineroCommand command) {
        // Validar si la cuenta existe (opcional, si hay eventos)
        List<EventStoreEntity> eventos = eventStoreRepository.findByAggregateIdOrderByTimestampAsc(command.cuentaId());
        if (eventos.isEmpty()) {
            throw new IllegalArgumentException("La cuenta no existe.");
        }

        if (command.monto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser mayor a cero.");
        }

        DineroDepositadoEvent event = new DineroDepositadoEvent(command.cuentaId(), command.monto());
        guardarYPublicarEvento(command.cuentaId(), "DineroDepositadoEvent", event);
    }

    @Transactional
    public void retirarDinero(RetirarDineroCommand command) {
        List<EventStoreEntity> eventos = eventStoreRepository.findByAggregateIdOrderByTimestampAsc(command.cuentaId());
        if (eventos.isEmpty()) {
            throw new IllegalArgumentException("La cuenta no existe.");
        }

        BigDecimal saldoActual = calcularSaldo(eventos);
        if (saldoActual.compareTo(command.monto()) < 0) {
            throw new IllegalArgumentException("Fondos insuficientes al retirar.");
        }

        if (command.monto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto a retirar debe ser mayor a cero.");
        }

        DineroRetiradoEvent event = new DineroRetiradoEvent(command.cuentaId(), command.monto());
        guardarYPublicarEvento(command.cuentaId(), "DineroRetiradoEvent", event);
    }

    private BigDecimal calcularSaldo(List<EventStoreEntity> eventos) {
        BigDecimal saldo = BigDecimal.ZERO;
        try {
            for (EventStoreEntity entidad : eventos) {
                switch (entidad.getEventType()) {
                    case "CuentaCreadaEvent":
                        CuentaCreadaEvent cce = objectMapper.readValue(entidad.getEventData(), CuentaCreadaEvent.class);
                        saldo = saldo.add(cce.getSaldoInicial());
                        break;
                    case "DineroDepositadoEvent":
                        DineroDepositadoEvent dde = objectMapper.readValue(entidad.getEventData(), DineroDepositadoEvent.class);
                        saldo = saldo.add(dde.getMonto());
                        break;
                    case "DineroRetiradoEvent":
                        DineroRetiradoEvent dre = objectMapper.readValue(entidad.getEventData(), DineroRetiradoEvent.class);
                        saldo = saldo.subtract(dre.getMonto());
                        break;
                }
            }
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al deserializar eventos", e);
        }
        return saldo;
    }

    private void guardarYPublicarEvento(String aggregateId, String eventType, BaseEvent event) {
        try {
            EventStoreEntity entity = new EventStoreEntity();
            entity.setAggregateId(aggregateId);
            entity.setEventType(eventType);
            entity.setEventData(objectMapper.writeValueAsString(event));
            entity.setTimestamp(event.getTimestamp() != null ? event.getTimestamp() : LocalDateTime.now());
            
            eventStoreRepository.save(entity);
            eventPublisher.publishEvent(event);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al serializar el evento", e);
        }
    }
}
