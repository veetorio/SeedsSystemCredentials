package com.br.seeds_credencial.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import lombok.Data;

@Data
public class UsuarioResponse {
    private UUID code;
    private String nome;
    private String email;
    private boolean credencia;
    private int participacaoCount;
    private List<LocalDate> participacao = List.of();

}