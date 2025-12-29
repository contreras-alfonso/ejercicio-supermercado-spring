package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.ProductoDTO;

import java.util.List;

public interface ProductoService {
    List<ProductoDTO> listar();

    ProductoDTO buscarPorId(Long id);

    ProductoDTO crear(ProductoDTO dto);

    ProductoDTO actualizar(Long id, ProductoDTO productoDTO);

    void eliminar(Long id);
}
