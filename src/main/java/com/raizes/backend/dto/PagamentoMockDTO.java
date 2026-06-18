package com.raizes.backend.dto;

public class PagamentoMockDTO {
    private Long pedidoId;
    private boolean aprovado;
    private String mensagem;

    public PagamentoMockDTO() {}
    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }
    public boolean isAprovado() { return aprovado; }
    public void setAprovado(boolean aprovado) { this.aprovado = aprovado; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
}