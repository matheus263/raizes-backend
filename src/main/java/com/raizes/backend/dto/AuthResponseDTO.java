package com.raizes.backend.dto;

public class AuthResponseDTO {
    private String token;
    private String tipo;
    private Long usuarioId;
    private String role;

    public AuthResponseDTO(String token, String tipo, Long usuarioId, String role) {
        this.token = token;
        this.tipo = tipo;
        this.usuarioId = usuarioId;
        this.role = role;
    }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}