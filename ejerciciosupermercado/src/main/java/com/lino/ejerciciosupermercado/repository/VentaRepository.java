package com.lino.ejerciciosupermercado.repository;

import com.lino.ejerciciosupermercado.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {
}
