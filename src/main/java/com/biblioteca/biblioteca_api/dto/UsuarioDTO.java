// UsuarioDTO.java
package com.biblioteca.biblioteca_api.dto;

import java.util.List;

public class UsuarioDTO {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private List<PrestamoDTO> prestamos;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public List<PrestamoDTO> getPrestamos() { return prestamos; }
    public void setPrestamos(List<PrestamoDTO> prestamos) { this.prestamos = prestamos; }
}
