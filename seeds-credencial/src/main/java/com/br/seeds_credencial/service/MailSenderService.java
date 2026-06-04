package com.br.seeds_credencial.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.br.seeds_credencial.config.RabbitMQConfig;
import com.br.seeds_credencial.dto.UsuarioResponse;

@Service
public class MailSenderService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private RabbitMQConfig rabbitMQConfig;

    public void sendEmail(UsuarioResponse response) {
        rabbitTemplate.convertAndSend(
            rabbitMQConfig.EXCHANGE_NAME, rabbitMQConfig.ROUTING_KEY, response);
    }
}
