package dev.gabriel.agendamento_barber.repository;

import dev.gabriel.agendamento_barber.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {

    boolean existsByCpf(String cpf);

    Optional<ClienteEntity> findByCpf(String cpf);
}
