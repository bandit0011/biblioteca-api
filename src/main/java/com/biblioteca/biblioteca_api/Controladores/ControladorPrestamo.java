package com.biblioteca.biblioteca_api.Controladores;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.biblioteca_api.Entidades.Prestamo;
import com.biblioteca.biblioteca_api.Mappers.PrestamoMapper;
import com.biblioteca.biblioteca_api.Servicios.ServicioPrestamo;
import com.biblioteca.biblioteca_api.dto.PrestamoDTO;

@RestController
@RequestMapping("/prestamos")
public class ControladorPrestamo {

    @Autowired
    private ServicioPrestamo prestamoService;

    // Crear préstamo
    @PostMapping
    public ResponseEntity<Prestamo> crear(@RequestParam Long usuarioId, @RequestParam Long libroId){
        return new ResponseEntity<>(prestamoService.crearPrestamo(usuarioId, libroId), HttpStatus.CREATED);
    }

    // Listar todos los préstamos con DTO
    @GetMapping
    public List<PrestamoDTO> listar() {
        return prestamoService.listarPrestamos()
                              .stream()
                              .map(PrestamoMapper::toDTO)
                              .collect(Collectors.toList());
    }

    // Obtener préstamo por id con DTO
    @GetMapping("/{id}")
    public ResponseEntity<PrestamoDTO> obtener(@PathVariable Long id){
        Prestamo prestamo = prestamoService.obtenerPorId(id);
        return ResponseEntity.ok(PrestamoMapper.toDTO(prestamo));
    }

    // Devolver libro
    @PutMapping("/devolver/{id}")
    public ResponseEntity<Prestamo> devolver(@PathVariable Long id){
        return ResponseEntity.ok(prestamoService.devolverLibro(id));
    }
}
