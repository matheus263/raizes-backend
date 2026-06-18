package com.raizes.backend.controller;

import com.raizes.backend.dto.PedidoRequestDTO;
import com.raizes.backend.model.CanalPedido;
import com.raizes.backend.model.Pedido;
import com.raizes.backend.model.StatusPedido;
import com.raizes.backend.model.Usuario;
import com.raizes.backend.repository.UsuarioRepository;
import com.raizes.backend.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired private PedidoService pedidoService;
    @Autowired private UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@Valid @RequestBody PedidoRequestDTO request) {
        // Usa o primeiro usuário do banco como cliente (para teste)
        Usuario cliente = usuarioRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Nenhum usuário encontrado. Cadastre um usuário primeiro."));
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.criarPedido(request, cliente));
    }

    @GetMapping
    public ResponseEntity<List<Pedido>> listarPorCanal(@RequestParam(required = false) CanalPedido canal) {
        if (canal != null) {
            return ResponseEntity.ok(pedidoService.listarPorCanal(canal));
        }
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id, @RequestParam StatusPedido status) {
        return ResponseEntity.ok(pedidoService.atualizarStatus(id, status));
    }
}