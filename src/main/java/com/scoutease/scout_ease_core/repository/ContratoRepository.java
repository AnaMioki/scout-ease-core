package com.scoutease.scout_ease_core.repository;

import com.scoutease.scout_ease_core.entity.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {

    List<Contrato> findByGrupoEscoteiro_IdGrupoEscoteiro(Long idGrupo);
}
