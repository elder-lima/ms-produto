package dev.elder.ms_produto.domain.produto.dtos.request;


import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record ProdutoUpdateRequest(

        String nome,
        String descricao,
        
        @Positive(message = "Preço deve ser positivo")
        BigDecimal preco,

        String imageUrl,

        @Positive
        Integer quantidadeEstoque,

        Set<UUID> categorias
) {
}

