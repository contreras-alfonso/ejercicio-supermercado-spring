package com.lino.ejerciciosupermercado.controller;

import com.lino.ejerciciosupermercado.dto.ProductoMasVendidoDTO;
import com.lino.ejerciciosupermercado.service.EstadisticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")
@RequiredArgsConstructor
public class EstadisticaController {
    private final EstadisticaService estadisticaService;

    @GetMapping("/producto-mas-vendido")
    public ProductoMasVendidoDTO productoMasVendido() {
        return estadisticaService.productoMasVendido();
    }
}
