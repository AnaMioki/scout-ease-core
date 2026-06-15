package com.scoutease.scout_ease_core.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "contrato")
public class Contrato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrato;

    private BigDecimal valorMensalidade;

    private LocalDate diaVencimento;

    private Boolean ativo;

    @ManyToOne
    @JoinColumn(name = "id_grupo_escoteiro")
    private GrupoEscoteiro grupoEscoteiro;

    @OneToMany(mappedBy = "contrato")
    private List<Escoteiro> escoteiros;
}