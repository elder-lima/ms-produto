package dev.elder.ms_produto.consumer.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record Itens(
        UUID produtoId,
        String nome,
        BigDecimal preco,
        Integer quantidade
) {
}
