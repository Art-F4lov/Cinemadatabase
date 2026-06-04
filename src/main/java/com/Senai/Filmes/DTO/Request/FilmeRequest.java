package com.Senai.Filmes.DTO.Request;

import com.Senai.Filmes.Model.Enums.GeneroFilme;

import java.util.UUID;

public record FilmeRequest(
        UUID id,
        String Titulo,
        String Descricao,
        String urlPoster,
        GeneroFilme genero,
        Integer duracaominuto
) { }
