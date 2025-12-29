package com.lino.ejerciciosupermercado.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDTO {
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Double total;
    private Long idSucursal;
    private List<DetalleVentaDTO> detalles;
}
