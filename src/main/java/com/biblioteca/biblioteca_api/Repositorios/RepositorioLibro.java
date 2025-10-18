package com.biblioteca.biblioteca_api.Repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.biblioteca.biblioteca_api.Entidades.Libro;

@Repository
public interface RepositorioLibro extends JpaRepository<Libro, Long> {
    Optional<Libro> findByIsbn(String isbn); // para validar ISBN único
}
