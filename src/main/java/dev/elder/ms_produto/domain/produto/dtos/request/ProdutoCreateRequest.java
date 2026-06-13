package dev.elder.ms_produto.domain.produto.dtos.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record ProdutoCreateRequest(

        @NotBlank(message = "Nome do produto é obrigatório")
        @Size(max = 100)
        String nome,
        
        @NotBlank(message = "Descrição do produto é obrigatória")
        String descricao,
        
        @NotNull(message = "Preço é obrigatório")
        @Positive(message = "Preço deve ser positivo")
        BigDecimal preco,
        
        @NotBlank(message = "URL da imagem é obrigatória")
        String imageUrl,

        @NotNull
        @Positive
        Integer quantidadeEstoque,

        @NotEmpty
        Set<UUID> categorias
) {
}

