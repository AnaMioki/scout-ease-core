package com.scoutease.scout_ease_core.service;

import com.scoutease.scout_ease_core.dtos.request.MensalidadePagamentoDTO;
import com.scoutease.scout_ease_core.entity.Mensalidade;
import com.scoutease.scout_ease_core.enums.StatusMensalidade;
import com.scoutease.scout_ease_core.mapper.EscoteiroMapper;
import com.scoutease.scout_ease_core.mapper.MensalidadeMapper;
import com.scoutease.scout_ease_core.repository.MensalidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MensalidadeService {

    @Autowired
    private MensalidadeRepository mensalidadeRepository;

    @Autowired
    private MensalidadeMapper mensalidadeMapper;

    public void pagar(MensalidadePagamentoDTO dto) {

        Mensalidade mensalidadeEntidade = mensalidadeMapper.toEntity(dto);

        Mensalidade mensalidade = mensalidadeRepository.findById(dto.idMensalidade())
                .orElseThrow(() -> new RuntimeException("Mensalidade não encontrada"));


        mensalidadeEntidade.setDataPagamento(mensalidade.getDataPagamento());
        mensalidadeEntidade.setStatus(StatusMensalidade.PAGO);

        mensalidadeRepository.save(mensalidade);
    }

    public List<Mensalidade> listarPorEscoteiro(Long idEscoteiro) {
        return mensalidadeRepository.findByEscoteiro_IdEscoteiro(idEscoteiro);
    }
}
