package com.biblioteca.biblioteca_api.Servicios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.biblioteca_api.Entidades.Libro;
import com.biblioteca.biblioteca_api.Entidades.Prestamo;
import com.biblioteca.biblioteca_api.Entidades.Usuario;
import com.biblioteca.biblioteca_api.Repositorios.RepositorioPrestamo;
import com.biblioteca.biblioteca_api.exception.BadRequestException;

@Service
public class ServicioPrestamo {

    @Autowired
    private RepositorioPrestamo prestamoRepo;

    @Autowired
    private ServicioUsuario usuarioService;

    @Autowired
    private ServicioLibro libroService;

    // Crear préstamo
    public Prestamo crearPrestamo(Long usuarioId, Long libroId) {
        Usuario usuario = usuarioService.obtenerPorId(usuarioId);
        Libro libro = libroService.obtenerPorId(libroId);

        if (!libro.getDisponible()) {
            throw new BadRequestException("El libro no está disponible para préstamo");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(LocalDate.now());

        libro.setDisponible(false); // marcar como no disponible
        libroService.actualizarLibro(libro.getId(), libro);

        return prestamoRepo.save(prestamo);
    }

    // Listar todos los préstamos
    public List<Prestamo> listarPrestamos() {
        return prestamoRepo.findAll();
    }

    // Devolver libro
    public Prestamo devolverLibro(Long prestamoId) {
        Prestamo prestamo = prestamoRepo.findById(prestamoId)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.setFechaDevolucion(LocalDate.now());
        Libro libro = prestamo.getLibro();
        libro.setDisponible(true);
        libroService.actualizarLibro(libro.getId(), libro);

        return prestamoRepo.save(prestamo);
    }

    // Obtener préstamo por id
    public Prestamo obtenerPorId(Long id) {
        return prestamoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));
    }
}
