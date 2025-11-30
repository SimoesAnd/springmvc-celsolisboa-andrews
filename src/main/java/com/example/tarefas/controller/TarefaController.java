package com.example.tarefas.controller;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.service.TarefaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.List;
@RestController @RequestMapping("/tarefas")
public class TarefaController {
  private final TarefaService s;
  public TarefaController(TarefaService sv){this.s=sv;}
  @PostMapping public ResponseEntity<Tarefa> criar(@RequestBody Tarefa t){return new ResponseEntity<>(s.criar(t),HttpStatus.CREATED);}
  @GetMapping public List<Tarefa> listar(){return s.listar();}
  @PutMapping("/{id}") public ResponseEntity<Tarefa> atualizar(@PathVariable Long id,@RequestBody Tarefa t){return ResponseEntity.ok(s.atualizar(id,t));}
  @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id){s.deletar(id); return ResponseEntity.noContent().build();}
}