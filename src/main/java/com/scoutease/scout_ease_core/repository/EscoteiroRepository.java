package com.scoutease.scout_ease_core.repository;

import com.scoutease.scout_ease_core.entity.Escoteiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EscoteiroRepository extends JpaRepository<Escoteiro, Long> {

    List<Escoteiro> findByContrato_IdContrato(Long idContrato);

    Optional<Escoteiro> findByRegistro(String registro);
}
