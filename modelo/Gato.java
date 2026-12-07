package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Gato {
    public static final int FOME_MAXIMA = 10;
    public static final int FOME_INICIAL = 5;
    public static final int FOME_POR_DIA = 2;
    public static final int FOME_POR_TAREFA = 1;
    public static final int LIMITE_DIARIO = 10;
    private static final int FOME_ALTA = 7;
    private static final int FOME_BAIXA = 3;

    private String nome;
    private int fome; // 0 = satisfeito | 10 = morrendo de fome
    private int tarefasHoje;
    private LocalDate ultimaInteracao;

    // Gato NOVO
    public Gato(String nome) {
        setNome(nome);
        this.fome = FOME_INICIAL;
        this.tarefasHoje = 0;
        this.ultimaInteracao = LocalDate.now();
    }

    // Gato CARREGADO do arquivo
    public Gato(String nome, int fome, int tarefasHoje, LocalDate ultimaInteracao) {
        setNome(nome);
        this.fome = limitarFome(fome);
        this.tarefasHoje = Math.max(0, tarefasHoje);
        this.ultimaInteracao = (ultimaInteracao != null) ? ultimaInteracao : LocalDate.now();
    }

    // Confere quantos dias ficaram sem tarefas para calcular a fome
    public void atualizarPelaData() {
        LocalDate hoje = LocalDate.now();
        long dias = ChronoUnit.DAYS.between(ultimaInteracao, hoje);
        if (dias > 0) {
            fome = limitarFome(fome + (int) dias * FOME_POR_DIA);
            tarefasHoje = 0;
            ultimaInteracao = hoje;
        }
    }

    // Chamado quando uma tarefa é concluída
    public void alimentar() {
        atualizarPelaData();
        fome = limitarFome(fome - FOME_POR_TAREFA);
        tarefasHoje++;
    }

    // Calculo do estado
    public EstadoGato getEstado() {
        if (tarefasHoje > LIMITE_DIARIO) {
            return EstadoGato.CHEIO;
        } else if (fome >= FOME_ALTA) {
            return EstadoGato.FAMINTO;
        } else if (fome <= FOME_BAIXA) {
            return EstadoGato.SATISFEITO;
        } else {
            return EstadoGato.NORMAL;
        }
    }

    public String getMensagem() {
        switch (getEstado()) {
            case FAMINTO:
                return "Miau... me dê um prato de comida ;(";
            case NORMAL:
                return "Miau! Que tal fazer uma tarefa?";
            case SATISFEITO:
                return "Purrr... estou satisfeito!";
            case CHEIO:
                return "Tô cheio demais! Hora de descansar, você merece!";
            default:
                return "...";
        }
    }

    private int limitarFome(int valor) {
        return Math.max(0, Math.min(FOME_MAXIMA, valor));
    }

    // Getters e setter
    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }
    public int getFome() { return fome; }
    public int getTarefasHoje() { return tarefasHoje; }
    public LocalDate getUltimaInteracao() { return ultimaInteracao; }
}