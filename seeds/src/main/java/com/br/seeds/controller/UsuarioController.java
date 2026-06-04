package com.br.seeds.controller;

import com.br.seeds.dto.UsuarioRequest;
import com.br.seeds.dto.UsuarioResponse;
import com.br.seeds.model.Usuario;
import com.br.seeds.service.UsuarioService;
import com.br.seeds.service.mapper.UserMapper;

import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService service;
    private final UserMapper mapper;

    @PostMapping
    public ResponseEntity<UsuarioResponse> create(@RequestBody UsuarioRequest usuarioReq) {
        Usuario saved = service.save(usuarioReq);
        return new ResponseEntity<>(mapper.toUsuarioResponse(saved), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listAll() {
        List<UsuarioResponse> list = service.findAll().stream().map((e) -> {
            UsuarioResponse us = mapper.toUsuarioResponse(e);
            us.setParticipacaoCount(e.getParticipacao().size());
            us.setParticipacao(e.getParticipacao());
            return us;
        }).collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{code}")
    public ResponseEntity<UsuarioResponse> getById(@PathVariable UUID code) {
        Optional<Usuario> opt = service.findById(code);
        return opt.map(u -> ResponseEntity.ok(mapper.toUsuarioResponse(u))).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{code}")
    public ResponseEntity<Void> update(@PathVariable UUID code, @RequestBody UsuarioRequest usuarioReq) {
        Optional<Usuario> existing = service.findById(code);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable UUID code) {
        Optional<Usuario> existing = service.findById(code);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        service.delete(code);
        return ResponseEntity.noContent().build();
    }
}
