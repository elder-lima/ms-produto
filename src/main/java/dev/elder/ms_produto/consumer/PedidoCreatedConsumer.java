package dev.elder.ms_produto.consumer;

import dev.elder.ms_produto.consumer.dtos.PedidoCreatedEvent;
import dev.elder.ms_produto.service.ProdutoService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoCreatedConsumer {

    private final ProdutoService produtoService;

    public PedidoCreatedConsumer(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @RabbitListener(queues = "pedido.estoque.queue")
    public void consumePedidoCreatedQueue(PedidoCreatedEvent event) {
        produtoService.baixarEstoque(event);
    }

}
