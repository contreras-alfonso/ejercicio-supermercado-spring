package com.lino.ejerciciosupermercado.mapper;

import com.lino.ejerciciosupermercado.dto.DetalleVentaDTO;
import com.lino.ejerciciosupermercado.dto.ProductoDTO;
import com.lino.ejerciciosupermercado.dto.SucursalDTO;
import com.lino.ejerciciosupermercado.dto.VentaDTO;
import com.lino.ejerciciosupermercado.model.DetalleVenta;
import com.lino.ejerciciosupermercado.model.Producto;
import com.lino.ejerciciosupermercado.model.Sucursal;
import com.lino.ejerciciosupermercado.model.Venta;

public class Mapper {
    // Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto producto) {

        if (producto == null) return null;

        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .cantidad(producto.getCantidad()).build();
    }

    // Mapeo de Venta a VentaDTO

    public static VentaDTO toDTO(Venta venta) {

        if (venta == null) return null;

        Double total = venta.getDetalles().stream()
                .map(detalleVenta -> detalleVenta.getPrecio() * detalleVenta.getCantProd())
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .estado(venta.getEstado())
                .total(total)
                .idSucursal(venta.getSucursal().getId())
                .detalles(venta.getDetalles().stream().map(Mapper::toDTO).toList())
                .build();
    }

    // Mapeo de sucursal a SucursalDTO

    public static SucursalDTO toDTO(Sucursal sucursal) {

        if (sucursal == null) return null;

        return SucursalDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion()).build();
    }


    // Mapeo de detalleVenta a detalleVentaDTO
    public static DetalleVentaDTO toDTO(DetalleVenta detalleVenta) {

        if (detalleVenta == null) return null;

        return DetalleVentaDTO.builder()
                .id(detalleVenta.getId())
                .nombreProd(detalleVenta.getProducto().getNombre())
                .cantProd(detalleVenta.getCantProd())
                .precio(detalleVenta.getPrecio())
                .subtotal(detalleVenta.getPrecio() * detalleVenta.getCantProd()).build();
    }
}
