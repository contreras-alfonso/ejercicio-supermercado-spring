package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.ProductoDTO;
import com.lino.ejerciciosupermercado.exception.NotFoundException;
import com.lino.ejerciciosupermercado.exception.ResourceAlreadyExistsException;
import com.lino.ejerciciosupermercado.mapper.Mapper;
import com.lino.ejerciciosupermercado.model.Producto;
import com.lino.ejerciciosupermercado.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> listar() {
        return productoRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDTO buscarPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        return Mapper.toDTO(producto);
    }

    @Override
    @Transactional
    public ProductoDTO crear(ProductoDTO dto) {

        if (productoRepository.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new ResourceAlreadyExistsException("El nombre del producto ya existe");
        }

        Producto producto = Producto.builder()
                .nombre(dto.getNombre())
                .categoria(dto.getCategoria())
                .precio(dto.getPrecio())
                .cantidad(dto.getCantidad())
                .build();

        Producto newProducto = productoRepository.save(producto);
        return Mapper.toDTO(newProducto);
    }

    @Override
    @Transactional
    public ProductoDTO actualizar(Long id, ProductoDTO productoDTO) {
        //Buscar si existe el producto
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        if (!productoDTO.getNombre().equalsIgnoreCase(producto.getNombre())) {
            if (productoRepository.existsByNombreIgnoreCase(productoDTO.getNombre())) {
                throw new ResourceAlreadyExistsException("El nombre del producto ya existe");
            }
        }
        producto.setNombre(productoDTO.getNombre());
        producto.setCategoria(productoDTO.getCategoria());
        producto.setCantidad(productoDTO.getCantidad());
        producto.setPrecio(productoDTO.getPrecio());

        return Mapper.toDTO(productoRepository.save(producto));

    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no encontrado");
        }
        productoRepository.deleteById(id);
    }
}
