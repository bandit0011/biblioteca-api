package com.biblioteca.biblioteca_api.Servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.biblioteca_api.Entidades.Usuario;
import com.biblioteca.biblioteca_api.Repositorios.RepositorioUsuario;
import com.biblioteca.biblioteca_api.exception.BadRequestException;
import com.biblioteca.biblioteca_api.exception.ResourceNotFoundException;

@Service
public class ServicioUsuario {

    @Autowired
    private RepositorioUsuario usuarioRepo;

    // Crear usuario con validación de email único
    public Usuario crearUsuario(Usuario usuario) {
    // Validación de campos obligatorios
    if(usuario.getNombre() == null || usuario.getEmail() == null) {
        throw new BadRequestException("Nombre y email son obligatorios");
    }

    // Validar email único
    Optional<Usuario> existe = usuarioRepo.findByEmail(usuario.getEmail());
    if(existe.isPresent()) {
        throw new BadRequestException("Email ya registrado");
    }

    // Guardar usuario
    return usuarioRepo.save(usuario);
}

    // Listar todos los usuarios
    public List<Usuario> listarUsuarios() {
        return usuarioRepo.findAll();
    }

    // Actualizar usuario
    public Usuario actualizarUsuario(Long id, Usuario usuario) {
        Usuario existente = usuarioRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        existente.setNombre(usuario.getNombre());
        existente.setEmail(usuario.getEmail());
        existente.setTelefono(usuario.getTelefono());
        return usuarioRepo.save(existente);
    }

    // Eliminar usuario
    public void eliminarUsuario(Long id) {
        usuarioRepo.deleteById(id);
    }

    // Buscar por id
    public Usuario obtenerPorId(Long id) {
    return usuarioRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado")); 
    }   
}
