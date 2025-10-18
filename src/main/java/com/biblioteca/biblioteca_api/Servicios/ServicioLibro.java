package com.biblioteca.biblioteca_api.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.biblioteca_api.Entidades.Libro;
import com.biblioteca.biblioteca_api.Repositorios.RepositorioLibro;

@Service
public class ServicioLibro {

    @Autowired
    private RepositorioLibro libroRepo;

    // Crear libro con validación ISBN único
    public Libro crearLibro(Libro libro) {
        if(libro.getTitulo() == null || libro.getAutor() == null || libro.getIsbn() == null) {
            throw new RuntimeException("Todos los campos son obligatorios");
        }

        Optional<Libro> existe = libroRepo.findByIsbn(libro.getIsbn());
        if(existe.isPresent()) {
            throw new RuntimeException("ISBN ya registrado");
        }

        libro.setDisponible(true); // por defecto disponible
        return libroRepo.save(libro);
    }

    public List<Libro> listarLibros() {
        return libroRepo.findAll();
    }

    public Libro actualizarLibro(Long id, Libro libro) {
        Libro existente = libroRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        existente.setTitulo(libro.getTitulo());
        existente.setAutor(libro.getAutor());
        existente.setIsbn(libro.getIsbn());
        existente.setDisponible(libro.getDisponible());

        return libroRepo.save(existente);
    }

    public void eliminarLibro(Long id) {
        libroRepo.deleteById(id);
    }

    public Libro obtenerPorId(Long id) {
        return libroRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }
}
