package com.scoutease.scout_ease_core.repository;

import com.scoutease.scout_ease_core.entity.Mensalidade;
import com.scoutease.scout_ease_core.enums.StatusMensalidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MensalidadeRepository extends JpaRepository<Mensalidade, Long> {

    List<Mensalidade> findByEscoteiro_IdEscoteiro(Long idEscoteiro);

    List<Mensalidade> findByStatus(StatusMensalidade status);

    Optional<Mensalidade> findByEscoteiro_IdEscoteiroAndMesReferencia(
            Long idEscoteiro,
            LocalDate mesReferencia
    );
}
