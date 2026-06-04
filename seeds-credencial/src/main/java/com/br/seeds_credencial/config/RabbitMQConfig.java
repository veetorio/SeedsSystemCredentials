package com.br.seeds_credencial.config;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String QUEUE_NAME = "queue";
    public static final String EXCHANGE_NAME = "minhaExchange";
    public static final String ROUTING_KEY = "minhaRoutingKey";

    // Faz o seu consumidor criar a fila automaticamente se ela não existir no Docker
    @Bean
    public Queue credendciamentoQueue() {
        return new Queue(QUEUE_NAME + ".credenciamento", true); 
    }
    
    @Bean
    public Queue mailQueue() {
        return new Queue(QUEUE_NAME + ".mail", true); 
    }
    
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }

    // Garante que o consumidor consiga ler o JSON enviado pelo seeds
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
