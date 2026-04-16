package com.example.banco.query;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CuentaViewRepository extends JpaRepository<CuentaView, String> {
}
