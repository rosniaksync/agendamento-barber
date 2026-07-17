package dev.gabriel.agendamento_barber.repository;

import dev.gabriel.agendamento_barber.entity.ServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<ServicoEntity, Long> {

    boolean existsByNome(String nome);
}
