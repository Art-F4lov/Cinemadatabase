package com.Senai.Filmes.Controller;

import com.Senai.Filmes.DTO.Request.FilmeRequest;
import com.Senai.Filmes.DTO.Response.FilmeResponse;
import com.Senai.Filmes.Service.FilmeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Filmes", description = "Endpoint para gerenciamento de filmes do cinema")
@RestController
@CrossOrigin("*")
@RequestMapping("/api/filmes")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;

    @GetMapping
    @Operation(summary = "Listar todos os filmes", description = "Rota para listar todos os filems cadastrados")
    public ResponseEntity<List<FilmeResponse>> listarTodos(){
        List<FilmeResponse> filmes = filmeService.listarTodos();
        if(filmes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(filmes, HttpStatus.OK);

    }
    @GetMapping("/{id}")
    @Operation(summary = "Buscar filme por ID", description = "Rota para buscar qualquer filme usando apenas o id, retornando os detalhes de apenas um único filme")
    public ResponseEntity<FilmeResponse> BuscarporId(@PathVariable UUID id){
        return new ResponseEntity<>(filmeService.buscarPorFilmeId(id), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Criar filmes", description = "Cadastrar um novo filme")
    public ResponseEntity<FilmeResponse> criarFilme(@RequestBody FilmeRequest request){
        return new ResponseEntity<>(filmeService.cadastrarFilme(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar filme", description = "Atualiza os dados de um filme")
    public ResponseEntity<FilmeResponse> atualizarFilme(@PathVariable UUID id, @RequestBody FilmeRequest filmeRequest){
        return new ResponseEntity<>(filmeService.atualizarFilme(id, filmeRequest), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar filme", description = "Remove um filme do sistema")
        public ResponseEntity<FilmeResponse> deletarFilme(@PathVariable UUID id){
        filmeService.deletarFilme(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}