package com.scoutease.scout_ease_core.controller;

import com.scoutease.scout_ease_core.dtos.request.MensalidadePagamentoDTO;
import com.scoutease.scout_ease_core.entity.Mensalidade;
import com.scoutease.scout_ease_core.service.MensalidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensalidades")
public class MensalidadeController {

    @Autowired
    private MensalidadeService mensalidadeService;

    @PostMapping("/pagar")
    public ResponseEntity<Void> pagar(@RequestBody MensalidadePagamentoDTO dto) {
        mensalidadeService.pagar(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/escoteiro/{id}")
    public ResponseEntity<List<Mensalidade>> listarPorEscoteiro(@PathVariable Long id) {
        return ResponseEntity.ok(mensalidadeService.listarPorEscoteiro(id));
    }
}
