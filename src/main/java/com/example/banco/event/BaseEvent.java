package com.example.banco.event;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public abstract class BaseEvent {
    private String aggregateId;
    private LocalDateTime timestamp;

    protected BaseEvent(String aggregateId) {
        this.aggregateId = aggregateId;
        this.timestamp = LocalDateTime.now();
    }
}
