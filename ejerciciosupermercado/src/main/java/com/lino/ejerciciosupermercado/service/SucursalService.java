package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.SucursalDTO;

import java.util.List;

public interface SucursalService {
    List<SucursalDTO> listar();

    SucursalDTO buscarPorId(Long id);

    SucursalDTO crear(SucursalDTO dto);

    SucursalDTO actualizar(Long id, SucursalDTO sucursalDTO);

    void eliminar(Long id);
}
