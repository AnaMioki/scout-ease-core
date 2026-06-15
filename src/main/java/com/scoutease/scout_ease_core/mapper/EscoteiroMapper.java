package com.scoutease.scout_ease_core.mapper;

import com.scoutease.scout_ease_core.dtos.request.EscoteiroRequestDTO;
import com.scoutease.scout_ease_core.dtos.response.EscoteiroResponseDTO;
import com.scoutease.scout_ease_core.entity.Escoteiro;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EscoteiroMapper {

    Escoteiro toEntity(EscoteiroRequestDTO dto);

    EscoteiroResponseDTO toResponse(Escoteiro entity);
}