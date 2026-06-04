package com.Senai.Filmes.Service;

import com.Senai.Filmes.DTO.Request.FilmeRequest;
import com.Senai.Filmes.DTO.Response.FilmeResponse;
import com.Senai.Filmes.Model.Filme;
import com.Senai.Filmes.Repository.IFilmeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FilmeService {

    @Autowired
    private IFilmeRepository filmeRepository;

    //CRUD
    //Método Listar todos
    public List<FilmeResponse> listarTodos() {
        return filmeRepository.findAll().stream().map(this::toResponse).toList();
    }

    //getbyfilmeid
    public FilmeResponse buscarPorFilmeId (UUID id){
        Filme filme = filmeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Filme não encontrado"));

        return toResponse(filme);
    }

    //cadastrar os filmes
    public FilmeResponse cadastrarFilme(FilmeRequest request){
        Filme filme = new Filme();
        filme.setTitulo(request.Titulo());
        filme.setDescricao(request.Descricao());
        filme.setUrlPoster(request.urlPoster());
        filme.setGenero(request.genero());
        filme.setDuracaominuto(request.duracaominuto());

        return toResponse(filmeRepository.save(filme));
    }

    //att os filmes

    public FilmeResponse atualizarFilme(UUID id, FilmeRequest filmeRequest){
       Filme filme = filmeRepository.findById(id)
               .orElseThrow(() -> new EntityNotFoundException("Nenhum Filme encontrado!"));

       filme.setTitulo(filmeRequest.Titulo());
       filme.setDescricao(filmeRequest.Descricao());
       filme.setUrlPoster(filmeRequest.urlPoster());
       filme.setGenero(filmeRequest.genero());
       filme.setDuracaominuto(filmeRequest.duracaominuto());

       return toResponse(filmeRepository.save(filme));
    }

    //deletar os filmes
    public void deletarFilme(UUID id){
        Filme filme = filmeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nenhum Filme encontrado!"));

        filmeRepository.delete(filme);
    }








    private FilmeResponse toResponse(Filme filme) {
        return new FilmeResponse(
                filme.getId(),
                filme.getTitulo(),
                filme.getDescricao(),
                filme.getUrlPoster(),
                filme.getGenero(),
                filme.getDuracaominuto()
        );
    }
}
