package com.br.seeds.service;

import com.br.seeds.config.RabbitMQConfig;
import com.br.seeds.dto.UsuarioRequest;
import com.br.seeds.dto.UsuarioResponse;
import com.br.seeds.model.Usuario;
import com.br.seeds.repository.UsuarioRepository;
import com.br.seeds.service.mapper.UserMapper;

import lombok.AllArgsConstructor;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class UsuarioService {


    private final RabbitTemplate rabbitTemplate;
    private final UserMapper mapper;
    private final UsuarioRepository repository;


    public Usuario save(UsuarioRequest usuario) {
        var us = mapper.toUsuario(usuario);
        var user = repository.save(us);
        enviarCredencial(mapper.toUsuarioResponse(user));
        return user;
    }

    private void enviarCredencial(UsuarioResponse us){
        rabbitTemplate.convertAndSend(
            RabbitMQConfig.EXCHANGE_NAME,
            RabbitMQConfig.ROUTING_KEY,
            us
        );

    }

    public void credenciar(UUID code) {
        Optional<Usuario> opt = repository.findById(code);
        if (opt.isEmpty()) return;
        Usuario u = opt.get();
        if(!u.isCredencia()) {
            u.setCredencia(true);
        }
        if (!(u.getParticipacao().contains(java.time.LocalDate.now()))) {
            this.addParticipacao(u);
        }
        repository.save(u);
    }

    private void addParticipacao(Usuario usuario) {
        usuario.getParticipacao().add(java.time.LocalDate.now());
    }
    
    public List<Usuario> findAll() {
        return repository.findAll();
    }

    public Optional<Usuario> findById(UUID code) {
        return repository.findById(code);
    }

    public void delete(UUID code) {
        repository.deleteById(code);
    }
}
