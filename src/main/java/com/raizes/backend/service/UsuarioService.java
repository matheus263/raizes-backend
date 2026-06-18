package com.raizes.backend.service;

import com.raizes.backend.dto.LoginRequestDTO;
import com.raizes.backend.dto.AuthResponseDTO;
import com.raizes.backend.model.Usuario;
import com.raizes.backend.repository.UsuarioRepository;
import com.raizes.backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private JwtUtil jwtUtil;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthResponseDTO autenticar(LoginRequestDTO loginRequest) {
        Usuario usuario = usuarioRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));
        if (!passwordEncoder.matches(loginRequest.getSenha(), usuario.getSenha()))
            throw new RuntimeException("Senha inválida");
        String token = jwtUtil.gerarToken(usuario.getEmail(), usuario.getRole().name());
        return new AuthResponseDTO(token, "Bearer", usuario.getId(), usuario.getRole().name());
    }

    public Usuario cadastrar(Usuario usuario) {
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuarioRepository.save(usuario);
    }
}