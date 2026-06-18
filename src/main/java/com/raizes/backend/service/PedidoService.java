package com.raizes.backend.service;

import com.raizes.backend.dto.ItemPedidoDTO;
import com.raizes.backend.dto.PedidoRequestDTO;
import com.raizes.backend.model.*;
import com.raizes.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {
    @Autowired private PedidoRepository pedidoRepository;
    @Autowired private UnidadeRepository unidadeRepository;
    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private EstoqueRepository estoqueRepository;
    @Autowired private ItemPedidoRepository itemPedidoRepository;
    @Autowired private MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;
    @Autowired private FidelidadeRepository fidelidadeRepository;
    @Autowired private PagamentoMockService pagamentoMockService;

    @Transactional
    public Pedido criarPedido(PedidoRequestDTO request, Usuario cliente) {
        Unidade unidade = unidadeRepository.findById(request.getUnidadeId())
                .orElseThrow(() -> new RuntimeException("Unidade não encontrada"));

        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedidoDTO itemDTO : request.getItens()) {
            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado: " + itemDTO.getProdutoId()));
            Estoque estoque = estoqueRepository.findByUnidadeAndProduto(unidade, produto)
                    .orElseThrow(() -> new RuntimeException("Produto sem estoque cadastrado na unidade"));
            if (estoque.getQuantidade() < itemDTO.getQuantidade()) {
                throw new RuntimeException("Estoque insuficiente para o produto " + produto.getNome());
            }
            total = total.add(produto.getPreco().multiply(BigDecimal.valueOf(itemDTO.getQuantidade())));
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setUnidade(unidade);
        pedido.setCanalPedido(request.getCanalPedido());
        pedido.setStatus(StatusPedido.AGUARDANDO_PAGAMENTO);
        pedido.setTotal(total);
        pedido.setObservacao(request.getObservacao());
        pedido.setDataCriacao(LocalDateTime.now());
        pedido = pedidoRepository.save(pedido);

        for (ItemPedidoDTO itemDTO : request.getItens()) {
            Produto produto = produtoRepository.findById(itemDTO.getProdutoId()).get();
            Estoque estoque = estoqueRepository.findByUnidadeAndProduto(unidade, produto).get();

            // Atualiza estoque
            estoque.setQuantidade(estoque.getQuantidade() - itemDTO.getQuantidade());
            estoqueRepository.save(estoque);

            // Movimentação de estoque
            MovimentacaoEstoque mov = new MovimentacaoEstoque();
            mov.setEstoque(estoque);
            mov.setQuantidadeMovimentada(-itemDTO.getQuantidade());
            mov.setTipo("SAIDA");
            mov.setMotivo("VENDA");
            mov.setResponsavel(cliente);
            mov.setDataHora(LocalDateTime.now());
            movimentacaoEstoqueRepository.save(mov);

            // Item pedido
            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(itemDTO.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            item.setSubtotal(produto.getPreco().multiply(BigDecimal.valueOf(itemDTO.getQuantidade())));
            itemPedidoRepository.save(item);
        }

        // Pagamento mock
        var respostaPagamento = pagamentoMockService.processarPagamento(pedido.getId());
        if (respostaPagamento.isAprovado()) {
            pedido.setStatus(StatusPedido.PAGO);
            // Pontos fidelidade
            int pontos = total.divide(BigDecimal.TEN).intValue();
            Fidelidade fidelidade = fidelidadeRepository.findByCliente(cliente)
                    .orElse(new Fidelidade());
            fidelidade.setCliente(cliente);
            fidelidade.setPontos(fidelidade.getPontos() + pontos);
            fidelidade.setUltimaAtualizacao(LocalDateTime.now());
            fidelidade.setConsentimentoAtivo(true);
            fidelidadeRepository.save(fidelidade);
        } else {
            pedido.setStatus(StatusPedido.CANCELADO);
        }
        pedido.setDataAtualizacao(LocalDateTime.now());
        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarStatus(Long pedidoId, StatusPedido novoStatus) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus(novoStatus);
        pedido.setDataAtualizacao(LocalDateTime.now());
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarPorCanal(CanalPedido canal) {
        return pedidoRepository.findByCanalPedido(canal);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }
}