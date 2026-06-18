package com.raizes.backend.repository;

import com.raizes.backend.model.Pedido;
import com.raizes.backend.model.StatusPedido;
import com.raizes.backend.model.CanalPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteId(Long clienteId);
    List<Pedido> findByCanalPedido(CanalPedido canal);
    List<Pedido> findByStatus(StatusPedido status);
}