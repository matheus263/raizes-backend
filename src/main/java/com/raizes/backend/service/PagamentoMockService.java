package com.raizes.backend.service;

import com.raizes.backend.dto.PagamentoMockDTO;
import org.springframework.stereotype.Service;

@Service
public class PagamentoMockService {
    public PagamentoMockDTO processarPagamento(Long pedidoId) {
        boolean aprovado = Math.random() > 0.2;
        PagamentoMockDTO resposta = new PagamentoMockDTO();
        resposta.setPedidoId(pedidoId);
        resposta.setAprovado(aprovado);
        resposta.setMensagem(aprovado ? "Pagamento aprovado" : "Pagamento recusado");
        return resposta;
    }
}