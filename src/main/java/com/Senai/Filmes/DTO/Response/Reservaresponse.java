package com.Senai.Filmes.DTO.Response;

import com.Senai.Filmes.Model.Enums.StatusReserva;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record Reservaresponse(
        UUID id,
        SessaoResponse sessao,
                List<AssentoResponse> assentos,
        StatusReserva status,
        LocalDateTime criadoEm
) {
}
