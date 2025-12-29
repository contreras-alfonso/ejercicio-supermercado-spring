package com.lino.ejerciciosupermercado.repository;

import com.lino.ejerciciosupermercado.dto.ProductoMasVendidoDTO;
import com.lino.ejerciciosupermercado.model.DetalleVenta;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {
    @Query("""
            SELECT new com.lino.ejerciciosupermercado.dto.ProductoMasVendidoDTO(
              d.producto,
              SUM(d.cantProd)
            )
            FROM DetalleVenta d
            GROUP BY d.producto
            ORDER BY SUM(d.cantProd) DESC
            """)
    List<ProductoMasVendidoDTO> findProductoMasVendido(Pageable pageable);
}
