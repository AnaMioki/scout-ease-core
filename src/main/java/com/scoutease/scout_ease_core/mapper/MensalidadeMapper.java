package com.scoutease.scout_ease_core.mapper;

import com.scoutease.scout_ease_core.dtos.request.EscoteiroRequestDTO;
import com.scoutease.scout_ease_core.dtos.request.MensalidadePagamentoDTO;
import com.scoutease.scout_ease_core.dtos.response.MensalidadeResponseDTO;
import com.scoutease.scout_ease_core.entity.Escoteiro;
import com.scoutease.scout_ease_core.entity.Mensalidade;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MensalidadeMapper {

    Mensalidade toEntity(MensalidadePagamentoDTO dto);

    MensalidadeResponseDTO toResponse(Mensalidade entity);
}
