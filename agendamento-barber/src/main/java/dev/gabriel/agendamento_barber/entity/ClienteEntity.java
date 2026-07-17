package dev.gabriel.agendamento_barber.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String telefone;

    @Column(unique = true, nullable = false)
    private String cpf;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = true, unique = true, name = "usuario_id")
    private UsuarioEntity usuario;
}