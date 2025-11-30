package com.example.tarefas.service;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import org.junit.jupiter.api.*; import org.mockito.*;
import java.util.*; import static org.mockito.Mockito.*; import static org.junit.jupiter.api.Assertions.*;
class TarefaServiceTest{
  @Mock TarefaRepository repo; @InjectMocks TarefaService s;
  @BeforeEach void init(){MockitoAnnotations.openMocks(this);}
  @Test void criar(){Tarefa t=new Tarefa(); t.setDescricao("x");
    when(repo.save(any())).thenAnswer(i->i.getArgument(0));
    Tarefa r=s.criar(t); assertEquals("x",r.getDescricao()); verify(repo).save(any());
  }
}