package com.Senai.Filmes.Controller;

import com.Senai.Filmes.DTO.Request.SalaRequest;
import com.Senai.Filmes.DTO.Response.SalaResponse;
import com.Senai.Filmes.Service.FilmeService;
import com.Senai.Filmes.Service.SalaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Salas", description = "Endpoint para gerenciamento de salas do cinema")
@RestController
@CrossOrigin("*")
@RequestMapping("/api/salas")
public class SalaController {

    @Autowired
    private SalaService salaservice;

    @PostMapping
    @Operation(summary = "Cadastrar salas", description = "Rota para cadastrar uma nova sala com geração de assentos automatico")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SalaResponse> cadastrarSala(@RequestBody SalaRequest request) {
        return new ResponseEntity<>(salaservice.cadastrarSala(request), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Listar salas", description = "Lista todas as salas cadastradas")
    public ResponseEntity<List<SalaResponse>> listarSalas(){
        List<SalaResponse> salas = salaservice.listarSala();

        if (salas.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(salas, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Sala por ID", description = "Retorna os detalhes de uma sala")
    public ResponseEntity<SalaResponse> listarporID(@PathVariable UUID id) {
        return new ResponseEntity<>(salaservice.listarsSalaporId(id), HttpStatus.OK);
    }

    @DeleteMapping
    @Operation(summary = "Deletar sala", description = "Remove uma sala do sistema -> somente ADMIN")
    public ResponseEntity<Void> deletarSala(@PathVariable UUID id){
        salaservice.deletarPorId(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}

