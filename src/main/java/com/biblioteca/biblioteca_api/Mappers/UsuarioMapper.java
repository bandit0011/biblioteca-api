// UsuarioMapper.java
package com.biblioteca.biblioteca_api.Mappers;

import java.util.List;
import java.util.stream.Collectors;

import com.biblioteca.biblioteca_api.Entidades.Prestamo;
import com.biblioteca.biblioteca_api.Entidades.Usuario;
import com.biblioteca.biblioteca_api.dto.PrestamoDTO;
import com.biblioteca.biblioteca_api.dto.UsuarioDTO;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario usuario) {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setTelefono(usuario.getTelefono());

        // Convertir lista de prestamos
        List<PrestamoDTO> prestamosDTO = usuario.getPrestamos()
            .stream()
            .map(UsuarioMapper::prestamoToDTO)
            .collect(Collectors.toList());

        dto.setPrestamos(prestamosDTO);
        return dto;
    }

    private static PrestamoDTO prestamoToDTO(Prestamo prestamo) {
        PrestamoDTO dto = new PrestamoDTO();
        dto.setId(prestamo.getId());
        dto.setLibroTitulo(prestamo.getLibro().getTitulo());
        dto.setFechaPrestamo(prestamo.getFechaPrestamo());
        dto.setFechaDevolucion(prestamo.getFechaDevolucion());
        return dto;
    }
}
