package com.Senai.Filmes.Model;

import  com.Senai.Filmes.Model.Enums.GeneroFilme;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
@Table(name = "filmes")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "O título é Obrigatório")
    private String Titulo;
    @Column(columnDefinition =  "TEXT")
    private String Descricao; 

    private String urlPoster;
    @NotNull(message = "O gênero é obrigatório!")
    @Enumerated(EnumType.STRING)
    private GeneroFilme genero;
    @NotNull(message = "O campo minutos é obrigatório!")
    @Min(value = 80, message = "A duração deve ser maior que 80")
    private int duracaominuto;

}
