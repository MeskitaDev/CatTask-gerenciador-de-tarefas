package modelo;

import java.time.LocalDate; //pega a data do pc
import java.util.UUID; //gerar id ramdom

public class Tarefa {
    private String id;
    private String titulo;
    private String categoria;
    private LocalDate prazo; // pode ser null (tarefa sem prazo)
    private boolean concluida;

    // Construtor para tarefa NOVA
    public Tarefa(String titulo, String categoria, LocalDate prazo) {
        this.id = UUID.randomUUID().toString();
        setTitulo(titulo);
        this.categoria = categoria;
        this.prazo = prazo;
        this.concluida = false; // tarefa nova sempre começa pendente
    }

    // Construtor para tarefa CARREGADA do arquivo JSON
    public Tarefa(String id, String titulo, String categoria, LocalDate prazo, boolean concluida) {
        this.id = id;
        setTitulo(titulo);
        this.categoria = categoria;
        this.prazo = prazo;
        this.concluida = concluida;
    }

    public void concluir() {
        this.concluida = true;
    }

    // Só faz sentido se o prazo e a tarefa estiver pendente
    public boolean estaAtrasada() {
        return prazo != null && !concluida && prazo.isBefore(LocalDate.now());
    }

    // GETTERS E SETTERS
    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        this.titulo = titulo.trim();
    }

    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getPrazo() {
        return prazo;
    }
    public void setPrazo(LocalDate prazo) {
        this.prazo = prazo;
    }

    public boolean isConcluida() {
        return concluida;
    }
    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}