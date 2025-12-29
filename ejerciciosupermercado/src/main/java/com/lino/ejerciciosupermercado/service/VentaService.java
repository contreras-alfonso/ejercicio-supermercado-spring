package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.VentaDTO;

import java.util.List;

public interface VentaService {
    List<VentaDTO> listar();

    VentaDTO buscarPorId(Long id);

    VentaDTO crear(VentaDTO dto);

    VentaDTO actualizar(Long id, VentaDTO ventaDTO);

    void eliminar(Long id);
}
