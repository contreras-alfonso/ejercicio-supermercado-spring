package com.lino.ejerciciosupermercado.dto;

import com.lino.ejerciciosupermercado.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoMasVendidoDTO {
    private Producto producto;
    private Long cantidadVendida;
}
