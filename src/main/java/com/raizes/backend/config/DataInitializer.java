package com.raizes.backend.config;

import com.raizes.backend.model.*;
import com.raizes.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UnidadeRepository unidadeRepository;
    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private EstoqueRepository estoqueRepository;

    @Override
    public void run(String... args) throws Exception {
        if (unidadeRepository.count() == 0) {
            Unidade unidade = new Unidade();
            unidade.setNome("Loja Recife");
            unidade.setEndereco("Rua da Aurora, 123");
            unidade.setAtiva(true);
            unidadeRepository.save(unidade);

            Produto produto = new Produto();
            produto.setNome("Tapioca de Queijo");
            produto.setDescricao("Tapioca recheada com queijo coalho");
            produto.setPreco(new BigDecimal("12.50"));
            produto.setDisponivel(true);
            produtoRepository.save(produto);

            Estoque estoque = new Estoque();
            estoque.setUnidade(unidade);
            estoque.setProduto(produto);
            estoque.setQuantidade(100);
            estoqueRepository.save(estoque);

            System.out.println(" Dados iniciais inseridos!");
        }
    }
}	