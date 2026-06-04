package com.br.seeds_credencial.drivers;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.br.seeds_credencial.dto.UsuarioResponse;
import com.br.seeds_credencial.service.QrCodeService;

@Component
public class CredenciamentoDriver {

    @Autowired
    private QrCodeService credenciamentoService;

    @RabbitListener(queues = "queue.credenciamento")
    public void receiveMessage(UsuarioResponse message) {
        credenciamentoService.generateQrCode(message);
        
    }
    
}
