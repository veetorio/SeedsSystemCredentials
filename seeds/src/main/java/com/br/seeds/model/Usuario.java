package com.br.seeds.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "usuario")
public class Usuario {

    @Id
    @Column(name = "code", nullable = false, updatable = false)
    private UUID code;

    @Column(name = "nome",length = 80, nullable = false)
    private String nome;

    @Column(name = "email", unique = true, length = 70, nullable = false)
    private String email;

    @Column(name = "credencia", nullable = false )
    private boolean credencia = false; 

    @ElementCollection
    @CollectionTable(name = "usuario_participacao", joinColumns = @JoinColumn(name = "usuario_code"))
    @Column(name = "data")
    private List<LocalDate> participacao = new ArrayList<>();

    public Usuario() {
    }

    @PrePersist
    public void prePersist() {
        if (this.code == null) this.code = UUID.randomUUID();
    }
}
