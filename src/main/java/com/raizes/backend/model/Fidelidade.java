package com.raizes.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fidelidade")
public class Fidelidade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne @JoinColumn(name = "cliente_id", nullable = false, unique = true) private Usuario cliente;
    private Integer pontos = 0;
    private LocalDateTime ultimaAtualizacao;
    private boolean consentimentoAtivo = false;

    public Fidelidade() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getCliente() { return cliente; }
    public void setCliente(Usuario cliente) { this.cliente = cliente; }
    public Integer getPontos() { return pontos; }
    public void setPontos(Integer pontos) { this.pontos = pontos; }
    public LocalDateTime getUltimaAtualizacao() { return ultimaAtualizacao; }
    public void setUltimaAtualizacao(LocalDateTime ultimaAtualizacao) { this.ultimaAtualizacao = ultimaAtualizacao; }
    public boolean isConsentimentoAtivo() { return consentimentoAtivo; }
    public void setConsentimentoAtivo(boolean consentimentoAtivo) { this.consentimentoAtivo = consentimentoAtivo; }
}