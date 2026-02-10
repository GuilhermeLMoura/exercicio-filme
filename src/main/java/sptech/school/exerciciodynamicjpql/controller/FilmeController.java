package sptech.school.exerciciodynamicjpql.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sptech.school.exerciciodynamicjpql.dto.FilmeConsultaDto;
import sptech.school.exerciciodynamicjpql.dto.FilmeCriacaoDto;
import sptech.school.exerciciodynamicjpql.dto.FilmeMapper;
import sptech.school.exerciciodynamicjpql.entity.Filme;
import sptech.school.exerciciodynamicjpql.repository.FilmeRepository;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/filmes")
@RequiredArgsConstructor
public class FilmeController {
    private FilmeRepository filmeRepository;


    //1.
    @GetMapping("/titulo")
    public ResponseEntity<List<FilmeConsultaDto>> buscarFilmePorTitulo(@RequestParam String nome) {
        List<Filme> filmes = filmeRepository.buscarPorTitulo(nome);

        if(filmes.isEmpty()){
            return ResponseEntity.status(204).build();
        }
        List<FilmeConsultaDto> filmesDtos = FilmeMapper.toDto(filmes);
        return ResponseEntity.ok(filmesDtos);
    }

    //2.
    @PostMapping
    public ResponseEntity<FilmeConsultaDto> criarFilme(@RequestBody @Valid FilmeCriacaoDto filme) {
        Filme filmeNovo = FilmeMapper.toEntity(filme);

        Filme filmeSalvo = filmeRepository.save(filmeNovo);

        FilmeConsultaDto filmeConsultaDto = FilmeMapper.toDto(filmeSalvo);


        return ResponseEntity.status(201).body(filmeConsultaDto);
    }

    //3.
    @GetMapping("/data&dataFim")
    public ResponseEntity<List<FilmeConsultaDto>> buscarFilmeEntreDatas(
            @RequestParam LocalDate dataInicio,
            @RequestParam LocalDate dataFim
    ) {
        List<Filme> filmes = filmeRepository.buscarPorData(dataInicio,dataFim);

        if(filmes.isEmpty()) {
            return ResponseEntity.status(204).build();
        }
        List<FilmeConsultaDto> filmeConsultaDtos = FilmeMapper.toDto(filmes);

        return ResponseEntity.ok(filmeConsultaDtos);
    }

    //4.
    @GetMapping("/menor-custo")
    public ResponseEntity<FilmeConsultaDto> buscarFilmeMaisBarato() {
        Filme filme = filmeRepository.buscaMenorCusto();

        if(filme == null){
            return ResponseEntity.status(404).build();
        }
        FilmeConsultaDto filmeConsultaDto = FilmeMapper.toDto(filme);

        return ResponseEntity.status(200).body(filmeConsultaDto);
    }
}

