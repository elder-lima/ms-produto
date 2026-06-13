package dev.elder.ms_produto.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue pedidoEstoqueQueue() {
        return new Queue("pedido.estoque.queue");
    }

    @Bean
    public TopicExchange pedidoExchange() {
        return new TopicExchange("pedido.exchange");
    }

    @Bean
    public Binding pedidoEstoqueBinding(Queue pedidoEstoqueQueue, TopicExchange pedidoExchange) {
        return BindingBuilder
                .bind(pedidoEstoqueQueue)
                .to(pedidoExchange)
                .with("pedido.criado");
    }

    @Bean
    public Jackson2JsonMessageConverter rabbitMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
