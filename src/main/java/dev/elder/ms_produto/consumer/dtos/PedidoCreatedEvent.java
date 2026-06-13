package dev.elder.ms_produto.consumer.dtos;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record PedidoCreatedEvent(
    UUID pedidoId,
    Set<Itens> itens,
    BigDecimal total
) {
}
