package com.example.tarefas.model;
import javax.persistence.*;
@Entity @Table(name="tarefas")
public class Tarefa {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
  private String descricao;
  private boolean concluida;
  public Tarefa() {}
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getDescricao(){return descricao;} public void setDescricao(String d){this.descricao=d;}
  public boolean isConcluida(){return concluida;} public void setConcluida(boolean c){this.concluida=c;}
}