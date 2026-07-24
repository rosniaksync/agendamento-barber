package dev.gabriel.agendamento_barber.repository;

import dev.gabriel.agendamento_barber.entity.AgendamentoEntity;
import dev.gabriel.agendamento_barber.entity.ProfissionalEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<AgendamentoEntity, Long> {

    List<AgendamentoEntity> findByProfissionalAndDataHoraInicioBetween(ProfissionalEntity profissional, LocalDateTime inicio, LocalDateTime fim);

    Page<AgendamentoEntity> findByDataHoraInicioBetween(LocalDateTime dataInicio, LocalDateTime dataFim, Pageable pageable);

    Page<AgendamentoEntity> findByProfissional(ProfissionalEntity profissional, Pageable pageable);

    Page
}