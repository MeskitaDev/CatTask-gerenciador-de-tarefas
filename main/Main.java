package main;

import gui.JanelaPrincipal;
import modelo.GerenciadorTarefas;
import save.ArmazenamentoCsv;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        ArmazenamentoCsv armazenamento = new ArmazenamentoCsv("save/dados.csv"); // <-- Arquivo de dados
        GerenciadorTarefas gerenciador = armazenamento.carregar("Mimi");

        SwingUtilities.invokeLater(() ->
                new JanelaPrincipal(gerenciador, armazenamento).setVisible(true));
    }
}