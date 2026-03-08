package com.mirella.forumhub.controller;

import org.springframework.http.ResponseEntity;
import java.net.URI;
import com.mirella.forumhub.domain.topico.DadosCadastroTopico;
import com.mirella.forumhub.domain.topico.Topico;
import com.mirella.forumhub.domain.topico.TopicoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico detalhar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody @jakarta.validation.Valid DadosCadastroTopico dados) {
        if (repository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem())) {
            return ResponseEntity.badRequest().body("Já existe um tópico com esse título e mensagem.");
        }
        var topico = new Topico(dados.titulo(), dados.mensagem(), dados.autor(), dados.curso());
        repository.save(topico);
        return ResponseEntity.created(URI.create("/topicos/" + topico.getId())).body(topico);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Topico atualizar(@PathVariable Long id, @RequestBody Topico dados) {
        Topico topico = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado"));

        if (dados.getTitulo() != null) topico.setTitulo(dados.getTitulo());
        if (dados.getMensagem() != null) topico.setMensagem(dados.getMensagem());
        if (dados.getAutor() != null) topico.setAutor(dados.getAutor());
        if (dados.getCurso() != null) topico.setCurso(dados.getCurso());

        return repository.save(topico);
    }
}