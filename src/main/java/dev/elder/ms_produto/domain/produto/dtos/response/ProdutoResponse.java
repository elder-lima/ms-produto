package dev.elder.ms_produto.domain.produto.dtos.response;

import dev.elder.ms_produto.domain.produto.Produto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProdutoResponse(
        UUID produtoId,
        String nome,
        String descricao,
        BigDecimal preco,
        String imageUrl,
        Integer quantidadeEstoque
) {
    public ProdutoResponse(Produto produto) {
        this(
                produto.getProdutoId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getImageUrl(),
                produto.getQuantidadeEstoque()
        );
    }
}

