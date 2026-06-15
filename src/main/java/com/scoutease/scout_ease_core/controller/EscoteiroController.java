package com.scoutease.scout_ease_core.controller;

import com.scoutease.scout_ease_core.dtos.request.EscoteiroRequestDTO;
import com.scoutease.scout_ease_core.entity.Escoteiro;
import com.scoutease.scout_ease_core.service.EscoteiroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/escoteiros")
public class EscoteiroController {

    @Autowired
    private EscoteiroService escoteiroService;

    @PostMapping
    public ResponseEntity<Escoteiro> criar(@RequestBody EscoteiroRequestDTO dto) {
        return ResponseEntity.ok(escoteiroService.criar(dto));
    }

    @GetMapping
    public ResponseEntity<List<Escoteiro>> listar() {
        return ResponseEntity.ok(escoteiroService.listarTodos());
    }
}
