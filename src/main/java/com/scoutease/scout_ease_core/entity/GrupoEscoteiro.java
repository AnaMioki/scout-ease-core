package com.scoutease.scout_ease_core.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name= "grupo_escoteiro")
public class GrupoEscoteiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idGrupoEscoteiro;
    private String nome;
    @OneToMany(mappedBy = "grupoEscoteiro")
    private List<Usuario> usuarios;
    @OneToMany(mappedBy = "grupoEscoteiro")
    private List<Escoteiro> escoteiros;
}
