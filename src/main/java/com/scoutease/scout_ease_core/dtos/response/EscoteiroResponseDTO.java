package com.scoutease.scout_ease_core.dtos.response;

public record EscoteiroResponseDTO(
        Long idEscoteiro,
        String registro,
        String nome,
        String responsavel,
        String statusContrato
) {}
