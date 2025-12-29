package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.ProductoMasVendidoDTO;
import com.lino.ejerciciosupermercado.repository.DetalleVentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstadisticaServiceImpl implements EstadisticaService {
    private final DetalleVentaRepository detalleVentaRepository;

    @Override
    public ProductoMasVendidoDTO productoMasVendido() {
        return detalleVentaRepository
                .findProductoMasVendido(PageRequest.of(0, 1))
                .stream()
                .findFirst()
                .orElse(null);
    }
}
