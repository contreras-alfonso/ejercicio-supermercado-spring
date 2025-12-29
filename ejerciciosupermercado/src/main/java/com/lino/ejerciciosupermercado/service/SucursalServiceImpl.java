package com.lino.ejerciciosupermercado.service;

import com.lino.ejerciciosupermercado.dto.SucursalDTO;
import com.lino.ejerciciosupermercado.exception.NotFoundException;
import com.lino.ejerciciosupermercado.mapper.Mapper;
import com.lino.ejerciciosupermercado.model.Sucursal;
import com.lino.ejerciciosupermercado.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SucursalServiceImpl implements SucursalService {
    private final SucursalRepository sucursalRepository;

    @Override
    @Transactional(readOnly = true)
    public List<SucursalDTO> listar() {
        return sucursalRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SucursalDTO buscarPorId(Long id) {
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        return Mapper.toDTO(sucursal);
    }


    @Override
    @Transactional
    public SucursalDTO crear(SucursalDTO sucursalDTO) {
        Sucursal sucursal = Sucursal.builder()
                .id(sucursalDTO.getId())
                .nombre(sucursalDTO.getNombre())
                .direccion(sucursalDTO.getDireccion())
                .build();

        return Mapper.toDTO(sucursalRepository.save(sucursal));
    }

    @Override
    @Transactional
    public SucursalDTO actualizar(Long id, SucursalDTO sucursalDTO) {
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        sucursal.setNombre(sucursalDTO.getNombre());
        sucursal.setDireccion(sucursalDTO.getDireccion());

        return Mapper.toDTO(sucursalRepository.save(sucursal));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {

        if (!sucursalRepository.existsById(id)) {
            throw new NotFoundException("Sucursal no encontrada");
        }
        sucursalRepository.deleteById(id);
    }
}
