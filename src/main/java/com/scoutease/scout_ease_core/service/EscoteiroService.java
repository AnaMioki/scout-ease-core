package com.scoutease.scout_ease_core.service;

import com.scoutease.scout_ease_core.dtos.request.EscoteiroRequestDTO;
import com.scoutease.scout_ease_core.entity.Contrato;
import com.scoutease.scout_ease_core.entity.Escoteiro;
import com.scoutease.scout_ease_core.mapper.EscoteiroMapper;
import com.scoutease.scout_ease_core.repository.ContratoRepository;
import com.scoutease.scout_ease_core.repository.EscoteiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EscoteiroService {

    @Autowired
    private EscoteiroRepository escoteiroRepository;

    @Autowired
    private ContratoRepository contratoRepository;

    @Autowired
    private EscoteiroMapper escoteiroMapper;

    public Escoteiro criar(EscoteiroRequestDTO dto) {

        Escoteiro escoteiroEntidade = escoteiroMapper.toEntity(dto);

        Contrato contrato = contratoRepository.findById(dto.idContrato())
                .orElseThrow(() -> new RuntimeException("Contrato não encontrado"));

        escoteiroEntidade.setContrato(contrato);

        return escoteiroRepository.save(escoteiroEntidade);
    }

    public List<Escoteiro> listarTodos() {
        return escoteiroRepository.findAll();
    }
}