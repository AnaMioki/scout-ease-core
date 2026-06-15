package com.scoutease.scout_ease_core.entity;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "escoteiro")
public class Escoteiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEscoteiro;
    @Column(unique = true)
    private String registro;
    private String nome;
    private Date dataNascimento;
    private String responsavel;
    private String celular;
    private Date dataVencimento;
    private String status;
    @ManyToOne
    @JoinColumn(name = "id_contrato")
    private Contrato contrato;
    @OneToMany(mappedBy = "escoteiro")
    private List<Mensalidade> mensalidades;
}
