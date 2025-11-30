package com.example.tarefas.service;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import com.example.tarefas.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TarefaService {
  private final TarefaRepository repo;
  public TarefaService(TarefaRepository r){this.repo=r;}
  public Tarefa criar(Tarefa t){return repo.save(t);}
  public List<Tarefa> listar(){return repo.findAll();}
  public Tarefa atualizar(Long id,Tarefa d){
    Tarefa e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Tarefa não encontrada "+id));
    e.setDescricao(d.getDescricao()); e.setConcluida(d.isConcluida()); return repo.save(e);
  }
  public void deletar(Long id){repo.delete(buscar(id));}
  public Tarefa buscar(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Tarefa não encontrada "+id));}
}