package dev.gabriel.agendamento_barber.repository;

import dev.gabriel.agendamento_barber.entity.ItemAgendamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemAgendamentoRepository extends JpaRepository<ItemAgendamentoEntity, Long> {
}