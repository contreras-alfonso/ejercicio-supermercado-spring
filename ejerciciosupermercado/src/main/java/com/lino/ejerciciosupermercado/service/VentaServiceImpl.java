package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.DetalleVentaDTO;
import com.lino.ejerciciosupermercado.dto.ProductoDTO;
import com.lino.ejerciciosupermercado.dto.VentaDTO;
import com.lino.ejerciciosupermercado.exception.NotFoundException;
import com.lino.ejerciciosupermercado.mapper.Mapper;
import com.lino.ejerciciosupermercado.model.DetalleVenta;
import com.lino.ejerciciosupermercado.model.Producto;
import com.lino.ejerciciosupermercado.model.Sucursal;
import com.lino.ejerciciosupermercado.model.Venta;
import com.lino.ejerciciosupermercado.repository.ProductoRepository;
import com.lino.ejerciciosupermercado.repository.SucursalRepository;
import com.lino.ejerciciosupermercado.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;

    @Override
    @Transactional(readOnly = true)
    public List<VentaDTO> listar() {
        return ventaRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public VentaDTO buscarPorId(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Venta no encontrada"));
        return Mapper.toDTO(venta);
    }

    @Override
    @Transactional
    public VentaDTO crear(VentaDTO ventaDTO) {

        if (ventaDTO == null) throw new RuntimeException("VentaDTO es null");
        if (ventaDTO.getIdSucursal() == null) throw new RuntimeException("Debe indicar la sucursal");
        if (ventaDTO.getDetalles() == null || ventaDTO.getDetalles().isEmpty())
            throw new RuntimeException("Debe incluir al menos un detalle");


        Sucursal sucursal = sucursalRepository.findById(ventaDTO.getIdSucursal())
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        Venta venta = new Venta();
        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());
        venta.setSucursal(sucursal);
        venta.setTotal(ventaDTO.getTotal());

        //List<DetalleVenta> detalles = new ArrayList<>();
        DetalleVenta detalleVenta;

        for (DetalleVentaDTO detalleVentaDTO : ventaDTO.getDetalles()) {
            Producto producto = productoRepository.findByNombreIgnoreCase(detalleVentaDTO.getNombreProd())
                    .orElseThrow(() -> new NotFoundException("Producto no encontrado: " + detalleVentaDTO.getNombreProd()));
            detalleVenta = DetalleVenta.builder()
                    .cantProd(detalleVentaDTO.getCantProd())
                    .precio(detalleVentaDTO.getPrecio())
                    .producto(producto)
                    //.venta(venta)
                    .build();
            venta.addDetalle(detalleVenta);
            //detalles.add(detalleVenta);
        }

        //venta.setDetalles(detalles);

        return Mapper.toDTO(ventaRepository.save(venta));
    }

    @Override
    @Transactional
    public VentaDTO actualizar(Long id, VentaDTO ventaDTO) {
        Venta ventaDb = ventaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Venta no encontrada"));

        if (ventaDTO.getDetalles() == null || ventaDTO.getDetalles().isEmpty())
            throw new RuntimeException("Debe incluir al menos un detalle");

        if (ventaDTO.getFecha() != null) {
            ventaDb.setFecha(ventaDTO.getFecha());
        }
        if (ventaDTO.getEstado() != null) {
            ventaDb.setEstado(ventaDTO.getEstado());
        }
        if (ventaDTO.getTotal() != null) {
            ventaDb.setTotal(ventaDTO.getTotal());
        }
        if (ventaDTO.getIdSucursal() != null) {
            Sucursal sucursal = sucursalRepository.findById(ventaDTO.getIdSucursal())
                    .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
            ventaDb.setSucursal(sucursal);
        }

        return Mapper.toDTO(ventaRepository.save(ventaDb));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!ventaRepository.existsById(id)) {
            throw new NotFoundException("La venta no encontrada");
        }
        ventaRepository.deleteById(id);
    }
}
