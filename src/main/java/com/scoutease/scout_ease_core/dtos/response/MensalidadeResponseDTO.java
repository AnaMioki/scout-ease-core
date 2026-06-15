package com.scoutease.scout_ease_core.dtos.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MensalidadeResponseDTO(
        Long idMensalidade,
        BigDecimal valor,
        LocalDate mesReferencia,
        String status
){};
