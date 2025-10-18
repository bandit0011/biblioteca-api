package com.biblioteca.biblioteca_api.Controladores;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.biblioteca_api.Entidades.Usuario;
import com.biblioteca.biblioteca_api.Mappers.UsuarioMapper;
import com.biblioteca.biblioteca_api.Servicios.ServicioUsuario;
import com.biblioteca.biblioteca_api.dto.UsuarioDTO;

@RestController
@RequestMapping("/usuarios")
public class ControladorUsuario {

    @Autowired
    private ServicioUsuario usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioDTO> crear(@RequestBody Usuario usuario){
        Usuario creado = usuarioService.crearUsuario(usuario);
        return new ResponseEntity<>(UsuarioMapper.toDTO(creado), HttpStatus.CREATED);
    }

    @GetMapping
    public List<UsuarioDTO> listar() {
        return usuarioService.listarUsuarios()
                             .stream()
                             .map(UsuarioMapper::toDTO)
                             .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> obtener(@PathVariable Long id){
        Usuario usuario = usuarioService.obtenerPorId(id);
        return ResponseEntity.ok(UsuarioMapper.toDTO(usuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> actualizar(@PathVariable Long id, @RequestBody Usuario usuario){
        Usuario actualizado = usuarioService.actualizarUsuario(id, usuario);
        return ResponseEntity.ok(UsuarioMapper.toDTO(actualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        usuarioService.eliminarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
