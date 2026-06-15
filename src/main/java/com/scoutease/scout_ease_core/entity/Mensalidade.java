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

    public Long getIdMensalidade() {
        return idMensalidade;
    }

    public void setIdMensalidade(Long idMensalidade) {
        this.idMensalidade = idMensalidade;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDate getMesReferencia() {
        return mesReferencia;
    }

    public void setMesReferencia(LocalDate mesReferencia) {
        this.mesReferencia = mesReferencia;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public StatusMensalidade getStatus() {
        return status;
    }

    public void setStatus(StatusMensalidade status) {
        this.status = status;
    }

    public Escoteiro getEscoteiro() {
        return escoteiro;
    }

    public void setEscoteiro(Escoteiro escoteiro) {
        this.escoteiro = escoteiro;
    }
}
