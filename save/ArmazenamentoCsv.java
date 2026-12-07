package save;

import modelo.Gato;
import modelo.GerenciadorTarefas;
import modelo.Tarefa;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List; 

public class ArmazenamentoCsv {
private static final String SEP = ";";
    private final Path caminho;

    public ArmazenamentoCsv(String caminhoArquivo) {
        this.caminho = Paths.get(caminhoArquivo);
    }

    // ---------- SALVAR ----------
    public void salvar(GerenciadorTarefas gerenciador) throws IOException {
        List<String> linhas = new ArrayList<>();

        Gato gato = gerenciador.getGato();
        linhas.add(String.join(SEP, "GATO",
                limpar(gato.getNome()),
                String.valueOf(gato.getFome()),
                String.valueOf(gato.getTarefasHoje()),
                gato.getUltimaInteracao().toString()));

        for (String categoria : gerenciador.getCategorias()) {
            linhas.add(String.join(SEP, "CATEGORIA", limpar(categoria)));
        }

        for (Tarefa t : gerenciador.listarTodas()) {
            linhas.add(String.join(SEP, "TAREFA",
                    t.getId(),
                    limpar(t.getTitulo()),
                    limpar(t.getCategoria()),
                    t.getPrazo() != null ? t.getPrazo().toString() : "",
                    String.valueOf(t.isConcluida())));
        }

        if (caminho.getParent() != null) {
            Files.createDirectories(caminho.getParent());
        }
        Files.write(caminho, linhas, StandardCharsets.UTF_8);
    }

    // ---------- CARREGAR ----------
    public GerenciadorTarefas carregar(String nomePadraoGato) {
        if (!Files.exists(caminho)) {
            return new GerenciadorTarefas(nomePadraoGato); // primeira execução
        }

        Gato gato = null;
        List<String> categorias = new ArrayList<>();
        List<Tarefa> tarefas = new ArrayList<>();

        try {
            for (String linha : Files.readAllLines(caminho, StandardCharsets.UTF_8)) {
                if (linha.isBlank()) continue;

                String[] c = linha.split(SEP, -1); // -1 mantém campos vazios no fin
                try {
                    switch (c[0]) {
                        case "GATO":
                            gato = new Gato(c[1],
                                    Integer.parseInt(c[2]),
                                    Integer.parseInt(c[3]),
                                    LocalDate.parse(c[4]));
                            break;
                        case "CATEGORIA":
                            categorias.add(c[1]);
                            break;
                        case "TAREFA":
                            tarefas.add(new Tarefa(c[1], c[2],
                                    c[3].isEmpty() ? null : c[3],
                                    c[4].isEmpty() ? null : LocalDate.parse(c[4]),
                                    Boolean.parseBoolean(c[5])));
                            break;
                        default:
                            break;
                    }
                } catch (RuntimeException e) {
                    System.err.println("Linha ignorada: " + linha);
                }
            }
        } catch (IOException e) {
            System.err.println("Não foi possível ler o arquivo: " + e.getMessage());
            return new GerenciadorTarefas(nomePadraoGato);
        }

        return new GerenciadorTarefas(tarefas, gato, categorias);
    }

    // Evita que o texto do usuário quebre o formato do arquivo
    private String limpar(String texto) {
        if (texto == null) return "";
        return texto.replace(SEP, ",").replace("\r", " ").replace("\n", " ");
    }
}