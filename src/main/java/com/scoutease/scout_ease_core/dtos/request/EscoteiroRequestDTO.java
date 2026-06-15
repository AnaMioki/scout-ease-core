package com.scoutease.scout_ease_core.dtos.request;

import java.time.LocalDate;

public record EscoteiroRequestDTO(
        String registro,
        String nome,
        LocalDate dataNascimento,
        String responsavel,
        String celular,
        Long idContrato
) {
    @Override
    public String registro() {
        return registro;
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public LocalDate dataNascimento() {
        return dataNascimento;
    }

    @Override
    public String responsavel() {
        return responsavel;
    }

    @Override
    public String celular() {
        return celular;
    }

    @Override
    public Long idContrato() {
        return idContrato;
    }
}