package com.scoutease.scout_ease_core.entity;

import com.scoutease.scout_ease_core.enums.StatusMensalidade;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "mensalidade",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"escoteiro_id", "mesReferencia"})
        })
public class Mensalidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMensalidade;

    private BigDecimal valor;

    private LocalDate mesReferencia;

    private LocalDate dataPagamento;

    @Enumerated(EnumType.STRING)
    private StatusMensalidade status;

    @ManyToOne
    @JoinColumn(name = "escoteiro_id")
    private Escoteiro escoteiro;
}
