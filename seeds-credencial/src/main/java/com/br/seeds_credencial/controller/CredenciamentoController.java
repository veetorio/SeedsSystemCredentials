package com.br.seeds_credencial.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.Data;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Data
class CredenciamentoRequest {
    private UUID code;
}

@RestController
@RequestMapping("/credenciamento")
public class CredenciamentoController {

    @PostMapping("/credenciar")
    public String getMethodName(@RequestBody CredenciamentoRequest request) {
        return new String();
    }

    @GetMapping("/status")
    public String getStatus() {
        return new String();
    }


    
}
