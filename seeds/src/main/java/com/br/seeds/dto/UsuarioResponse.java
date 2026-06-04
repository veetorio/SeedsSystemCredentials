package com.br.seeds.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class UsuarioResponse {
    private UUID code;
    private String nome;
    private String email;
    private boolean credencia;
    private int participacaoCount;
    private List<LocalDate> participacao = List.of();

}
