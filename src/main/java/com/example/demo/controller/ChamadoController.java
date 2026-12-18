package com.example.demo.controller;

import com.example.demo.model.Chamado;
import com.example.demo.model.Prioridade;
import com.example.demo.model.Status;
import com.example.demo.repository.ChamadoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoRepository repository;

    public ChamadoController(ChamadoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Chamado> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chamado> buscarPorId(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/setor")
    public List<Chamado> buscarPorSetor(@RequestParam String nome) {
        return repository.findBySetorIgnoreCase(nome);
    }

    @GetMapping("/prioridade")
    public List<Chamado> buscarPorPrioridade(@RequestParam String nivel) {
        Prioridade prioridade = Prioridade.valueOf(nivel.trim().toUpperCase());
        return repository.findByPrioridade(prioridade);
    }

    @GetMapping("/busca")
    public List<Chamado> buscarPorTitulo(@RequestParam String texto) {
        return repository.findByTituloContainingIgnoreCase(texto);
    }

    @GetMapping("/criticos")
    public List<Chamado> buscarCriticos() {
        return repository.findByPrioridadeAndStatusNot(Prioridade.ALTA, Status.RESOLVIDO);
    }

    @GetMapping("/resumo")
    public Map<String, Long> resumoChamados() {
        Map<String, Long> resumo = new LinkedHashMap<>();
        for (Status status : Status.values()) {
            resumo.put(status.name(), repository.countByStatus(status));
        }
        resumo.put("TOTAL", repository.count());
        return resumo;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Chamado cadastrar(@RequestBody Chamado novoChamado) {
        novoChamado.setId(UUID.randomUUID().toString());
        return repository.save(novoChamado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chamado> atualizar(
            @PathVariable String id,
            @RequestBody Chamado dadosAtualizados) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setTitulo(dadosAtualizados.getTitulo());
                    existente.setSolicitante(dadosAtualizados.getSolicitante());
                    existente.setSetor(dadosAtualizados.getSetor());
                    existente.setPrioridade(dadosAtualizados.getPrioridade());
                    existente.setStatus(dadosAtualizados.getStatus());
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable String id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
