package dev.gabriel.agendamento_barber.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "profissionais")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfissionalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String telefone;

    @Column(unique = true, nullable = false)
    private String cpf;

    private String endereco;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = true, unique = true, name = "usuario_id")
    private UsuarioEntity usuario;

    @ManyToMany(mappedBy = "profissionais")
    private List<ServicoEntity> servicos;
}