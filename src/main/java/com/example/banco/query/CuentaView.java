package com.example.banco.query;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "cuenta_view")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CuentaView {
    @Id
    private String id;
    
    private String titular;
    
    private BigDecimal saldo;
}
