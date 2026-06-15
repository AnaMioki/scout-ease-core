package com.scoutease.scout_ease_core.entity;

import com.scoutease.scout_ease_core.enums.PerfilUsuario;
import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;
    private String nome;

    @Column(unique = true, nullable = false)
    private String email;
    private String senha;

    @Enumerated(EnumType.STRING)
    private PerfilUsuario perfilUsuario;

    @ManyToOne
    @JoinColumn(name = "id_grupo_escoteiro")
    private Long idGrupoEscoteiro;

}
