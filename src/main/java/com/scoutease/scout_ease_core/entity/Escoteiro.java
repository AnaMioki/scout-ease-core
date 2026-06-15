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

    public Escoteiro(Long idEscoteiro, String registro, String nome, Date dataNascimento, String responsavel, String celular, Date dataVencimento, String status, Contrato contrato, List<Mensalidade> mensalidades) {
        this.idEscoteiro = idEscoteiro;
        this.registro = registro;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.responsavel = responsavel;
        this.celular = celular;
        this.dataVencimento = dataVencimento;
        this.status = status;
        this.contrato = contrato;
        this.mensalidades = mensalidades;
    }

    public Escoteiro() {

    }

    public Long getIdEscoteiro() {
        return idEscoteiro;
    }

    public void setIdEscoteiro(Long idEscoteiro) {
        this.idEscoteiro = idEscoteiro;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public Date getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(Date dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public List<Mensalidade> getMensalidades() {
        return mensalidades;
    }

    public void setMensalidades(List<Mensalidade> mensalidades) {
        this.mensalidades = mensalidades;
    }
}


