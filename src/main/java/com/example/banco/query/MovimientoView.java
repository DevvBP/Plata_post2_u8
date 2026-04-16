package com.example.banco.query;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movimiento_view")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoView {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cuentaId;
    private String tipoOperacion;
    private BigDecimal monto;
    private LocalDateTime fecha;
}
