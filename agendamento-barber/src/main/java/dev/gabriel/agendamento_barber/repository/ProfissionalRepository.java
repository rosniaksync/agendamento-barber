package dev.gabriel.agendamento_barber.repository;

import dev.gabriel.agendamento_barber.entity.ProfissionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfissionalRepository extends JpaRepository<ProfissionalEntity, Long> {

    boolean existsByCpf(String cpf);
}
