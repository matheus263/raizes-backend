package com.raizes.backend.dto;

import com.raizes.backend.model.CanalPedido;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class PedidoRequestDTO {
    @NotNull
    private CanalPedido canalPedido;
    @NotNull
    private Long unidadeId;
    private Long clienteId; // opcional
    @NotNull
    private List<ItemPedidoDTO> itens;
    private String observacao;

    public PedidoRequestDTO() {}

    public CanalPedido getCanalPedido() { return canalPedido; }
    public void setCanalPedido(CanalPedido canalPedido) { this.canalPedido = canalPedido; }
    public Long getUnidadeId() { return unidadeId; }
    public void setUnidadeId(Long unidadeId) { this.unidadeId = unidadeId; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public List<ItemPedidoDTO> getItens() { return itens; }
    public void setItens(List<ItemPedidoDTO> itens) { this.itens = itens; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}