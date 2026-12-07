package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<Tarefa> tarefas;
    private List<String> categorias = new ArrayList<>(List.of("Estudos", "Trabalho", "Pessoal"));
    private Gato gato;

    // Construtor sistema NOVO
    public GerenciadorTarefas(String nomeGato) {
        this.tarefas = new ArrayList<>();
        this.gato = new Gato(nomeGato);
    }

    // Construtor carregar dados CSV
    public GerenciadorTarefas(List<Tarefa> tarefasCarregadas, Gato gatoCarregado) {
        this.tarefas = (tarefasCarregadas != null) ? tarefasCarregadas : new ArrayList<>();
        this.gato = (gatoCarregado != null) ? gatoCarregado : new Gato("Mimi");
        this.gato.atualizarPelaData(); // Já atualiza a fome se passou dias sem abrir o app
    }
    // Construtor carregar dados CSV (com 3 parâmetros)
    public GerenciadorTarefas(List<Tarefa> tarefasCarregadas, Gato gatoCarregado, List<String> categoriasCarregadas) {
        this(tarefasCarregadas, gatoCarregado);
        if (categoriasCarregadas != null && !categoriasCarregadas.isEmpty()) {
            this.categorias = new ArrayList<>(categoriasCarregadas);
        }
    }

    // --- CATEGORIAS ---
    public List<String> getCategorias() {
        return new ArrayList<>(categorias);
    }

    public boolean adicionarCategoria(String nome) {
        if (nome == null || nome.trim().isEmpty()) return false;
        String limpa = nome.trim();
        if (!categorias.contains(limpa)) {
            categorias.add(limpa);
            return true;
        }
        return false;
    }

    // 1. CREATE (Adicionar Tarefa)
    public Tarefa adicionarTarefa(String titulo, String categoria, LocalDate prazo) {
        Tarefa nova = new Tarefa(titulo, categoria, prazo);
        tarefas.add(nova);
        return nova;
    }

    // 2. READ (Listar e Buscar Tarefas)
    public List<Tarefa> listarTodas() {
        return new ArrayList<>(tarefas);
    }

    public List<Tarefa> listarPendentes() {
        List<Tarefa> pendentes = new ArrayList<>();
        for (Tarefa t : tarefas) {
            if (!t.isConcluida()) {
                pendentes.add(t);
            }
        }
        return pendentes;
    }

    public Tarefa buscarPorId(String id) {
        for (Tarefa t : tarefas) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    // 3. UPDATE (Atualizar Tarefa e Concluir / Alimentar o Gato)
    public boolean atualizarTarefa(String id, String novoTitulo, String novaCategoria, LocalDate novoPrazo) {
        Tarefa t = buscarPorId(id);
        if (t != null) {
            t.setTitulo(novoTitulo); // Valida se não está vazio
            t.setCategoria(novaCategoria);
            t.setPrazo(novoPrazo);
            return true;
        }
        return false;
    }

    // Concluir tarefa alimenta o gato
    public boolean concluirTarefa(String id) {
        Tarefa t = buscarPorId(id);
        // Só alimenta se a tarefa existir e não estiver concluída
        if (t != null && !t.isConcluida()) {
            t.concluir();
            gato.alimentar();
            return true;
        }
        return false;
    }

    // 4. DELETE (Remover Tarefa)
    public boolean removerTarefa(String id) {
        Tarefa t = buscarPorId(id);
        if (t != null) {
            tarefas.remove(t);
            return true;
        }
        return false;
    }

    // GETTER DO GATO
    public Gato getGato() {
        return gato;
    }
}