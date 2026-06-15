package com.scoutease.scout_ease_core.dtos.request;

import java.time.LocalDate;

public record MensalidadePagamentoDTO(
        Long idMensalidade,
        LocalDate dataPagamento
) {
    @Override
    public Long idMensalidade() {
        return idMensalidade;
    }

    @Override
    public LocalDate dataPagamento() {
        return dataPagamento;
    }
}
