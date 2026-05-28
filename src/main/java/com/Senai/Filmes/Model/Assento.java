package com.Senai.Filmes.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@Entity
@Table(name = "Assentos")
public class Assento {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "É obrigatório escolher uma fileira!")
    private String fileira;

    @NotNull(message = "É obrigatório escolher um número de assento!")
    private String numeroFileira;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;

}
