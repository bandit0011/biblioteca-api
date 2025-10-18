package com.biblioteca.biblioteca_api.Mappers;

import com.biblioteca.biblioteca_api.Entidades.Prestamo;
import com.biblioteca.biblioteca_api.dto.PrestamoDTO;

public class PrestamoMapper {

    public static PrestamoDTO toDTO(Prestamo prestamo) {
        PrestamoDTO dto = new PrestamoDTO();
        dto.setId(prestamo.getId());
        dto.setLibroTitulo(prestamo.getLibro().getTitulo()); // solo el título del libro
        dto.setFechaPrestamo(prestamo.getFechaPrestamo());
        dto.setFechaDevolucion(prestamo.getFechaDevolucion());
        return dto;
    }
}
