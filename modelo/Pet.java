package modelo;

import java.time.LocalDate;

public class Pet {
    private String nome;
    private int fome; // 0 = satisfeito | 100 = morrendo de fome
    private int tarefasHoje;
    private LocalDate ultimaInteracao;

    // Construtor para novo Pet
    public Pet(String nome) {
        this.nome = nome;
        this.fome = 50; // Começa com fome media
        this.tarefasHoje = 0;
        this.ultimaInteracao = LocalDate.now();
    }

    // Construtor para carregar do JSON
    public Pet(String nome, int fome, int tarefasHoje, LocalDate ultimaInteracao) {
        this.nome = nome;
        this.fome = fome;
        this.tarefasHoje = tarefasHoje;
        this.ultimaInteracao = ultimaInteracao;
    }

    

    // Getters e Setters
    public String getNome() {
        return nome; 
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getFome() {
        return fome;
    }
    public int getTarefasHoje() {
        return tarefasHoje;
    }
    public LocalDate getUltimaInteracao() {
        return ultimaInteracao;
    }
}