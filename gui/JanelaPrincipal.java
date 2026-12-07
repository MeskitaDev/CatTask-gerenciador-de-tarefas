package gui;

import modelo.EstadoGato;
import modelo.Gato;
import modelo.GerenciadorTarefas;
import modelo.Tarefa;
import save.ArmazenamentoCsv;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class JanelaPrincipal extends JFrame {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final GerenciadorTarefas gerenciador;
    private final ArmazenamentoCsv armazenamento;
    private List<Tarefa> tarefasExibidas; // a linha da tabela = posição nesta lista

    // Painel do gato
    private final JLabel lblNomeGato = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblImagemGato = new JLabel("", SwingConstants.CENTER);
    private final JLabel lblMensagem = new JLabel("", SwingConstants.CENTER);
    private final JProgressBar barraFome = new JProgressBar(0, Gato.FOME_MAXIMA);

    // Formulário
    private final JTextField txtTitulo = new JTextField(15);
    private final JComboBox<String> cmbCategoria = new JComboBox<>();
    private final JCheckBox chkTemPrazo = new JCheckBox("Tem prazo");
    private final JTextField txtPrazo = new JTextField(8);

    // Tabela
    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public JanelaPrincipal(GerenciadorTarefas gerenciador, ArmazenamentoCsv armazenamento) { 
        super("Gerenciador de Tarefas com Gatinho");
        this.gerenciador = gerenciador;
        this.armazenamento = armazenamento;

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        add(criarPainelGato(), BorderLayout.WEST);
        add(criarPainelTarefas(), BorderLayout.CENTER);

        atualizarCategorias();
        atualizarTela();

        setSize(900, 520);
        setLocationRelativeTo(null); // centraliza na tela
    }

    // ---------- MONTAGEM DA JANELA ----------
    private JPanel criarPainelGato() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createTitledBorder("Seu gatinho"));
        painel.setPreferredSize(new Dimension(240, 0));

        lblNomeGato.setFont(lblNomeGato.getFont().deriveFont(Font.BOLD, 18f));
        barraFome.setStringPainted(true);

        JPanel sul = new JPanel(new GridLayout(2, 1, 5, 5));
        sul.add(barraFome);
        sul.add(lblMensagem);

        painel.add(lblNomeGato, BorderLayout.NORTH);
        painel.add(lblImagemGato, BorderLayout.CENTER);
        painel.add(sul, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarPainelTarefas() {
        JPanel painel = new JPanel(new BorderLayout(5, 5));
        painel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 5));
        painel.add(criarFormulario(), BorderLayout.NORTH);
        painel.add(criarTabela(), BorderLayout.CENTER);
        painel.add(criarBotoes(), BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarFormulario() {
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        form.setBorder(BorderFactory.createTitledBorder("Tarefa"));

        txtPrazo.setEnabled(false);
        txtPrazo.setToolTipText("dd/MM/aaaa");
        chkTemPrazo.addActionListener(e -> txtPrazo.setEnabled(chkTemPrazo.isSelected()));

        JButton btnNovaCategoria = new JButton("+");
        btnNovaCategoria.setToolTipText("Nova categoria");
        btnNovaCategoria.addActionListener(e -> novaCategoria());

        form.add(new JLabel("Título:"));
        form.add(txtTitulo);
        form.add(new JLabel("Categoria:"));
        form.add(cmbCategoria);
        form.add(btnNovaCategoria);
        form.add(chkTemPrazo);
        form.add(txtPrazo);
        return form;
    }

    private JScrollPane criarTabela() {
        modeloTabela = new DefaultTableModel(
                new String[]{"Título", "Categoria", "Prazo", "Concluída"}, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false; // a edição é feita pelo formulário
            }
        };
        tabela = new JTable(modeloTabela);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                preencherFormulario();
            }
        });
        return new JScrollPane(tabela);
    }

    private JPanel criarBotoes() {
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnConcluir = new JButton("Concluir (alimentar)");
        JButton btnRemover = new JButton("Remover");

        btnAdicionar.addActionListener(e -> adicionar());
        btnAtualizar.addActionListener(e -> atualizar());
        btnConcluir.addActionListener(e -> concluir());
        btnRemover.addActionListener(e -> remover());

        botoes.add(btnAdicionar);
        botoes.add(btnAtualizar);
        botoes.add(btnConcluir);
        botoes.add(btnRemover);
        return botoes;
    }

    // ---------- AÇÕES DOS BOTÕES ----------
    private void adicionar() {
        try {
            gerenciador.adicionarTarefa(txtTitulo.getText(), categoriaSelecionada(), lerPrazo());
            limparFormulario();
            salvarEAtualizar();
        } catch (IllegalArgumentException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    private void atualizar() {
        Tarefa tarefa = tarefaSelecionada();
        if (tarefa == null) return;
        try {
            gerenciador.atualizarTarefa(tarefa.getId(), txtTitulo.getText(),
                    categoriaSelecionada(), lerPrazo());
            limparFormulario();
            salvarEAtualizar();
        } catch (IllegalArgumentException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    private void concluir() {
        Tarefa tarefa = tarefaSelecionada();
        if (tarefa == null) return;
        if (!gerenciador.concluirTarefa(tarefa.getId())) {
            JOptionPane.showMessageDialog(this, "Essa tarefa já está concluída.");
            return;
        }
        limparFormulario();
        salvarEAtualizar();
        if (gerenciador.getGato().getEstado() == EstadoGato.CHEIO) {
            JOptionPane.showMessageDialog(this, gerenciador.getGato().getMensagem());
        }
    }

    private void remover() {
        Tarefa tarefa = tarefaSelecionada();
        if (tarefa == null) return;
        int resposta = JOptionPane.showConfirmDialog(this,
                "Remover a tarefa \"" + tarefa.getTitulo() + "\"?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            gerenciador.removerTarefa(tarefa.getId());
            limparFormulario();
            salvarEAtualizar();
        }
    }

    private void novaCategoria() {
        String nome = JOptionPane.showInputDialog(this, "Nome da nova categoria:");
        if (nome != null && gerenciador.adicionarCategoria(nome)) {
            atualizarCategorias();
            cmbCategoria.setSelectedItem(nome.trim());
            salvarEAtualizar();
        }
    }

    // ---------- AUXILIARES ----------
    private Tarefa tarefaSelecionada() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa na tabela.");
            return null;
        }
        return tarefasExibidas.get(linha);
    }

    private String categoriaSelecionada() {
        return (String) cmbCategoria.getSelectedItem(); // null se não houver categorias
    }

    private LocalDate lerPrazo() {
        if (!chkTemPrazo.isSelected()) {
            return null;
        }
        try {
            return LocalDate.parse(txtPrazo.getText().trim(), FORMATO);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use o formato dd/MM/aaaa.");
        }
    }

    private void preencherFormulario() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) return;
        Tarefa t = tarefasExibidas.get(linha);
        txtTitulo.setText(t.getTitulo());
        cmbCategoria.setSelectedItem(t.getCategoria());
        chkTemPrazo.setSelected(t.getPrazo() != null);
        txtPrazo.setEnabled(t.getPrazo() != null);
        txtPrazo.setText(t.getPrazo() != null ? t.getPrazo().format(FORMATO) : "");
    }

    private void limparFormulario() {
        txtTitulo.setText("");
        chkTemPrazo.setSelected(false);
        txtPrazo.setText("");
        txtPrazo.setEnabled(false);
        tabela.clearSelection();
    }

    private void salvarEAtualizar() {
        try {
            armazenamento.salvar(gerenciador);
        } catch (IOException e) {
            mostrarErro("Não foi possível salvar: " + e.getMessage());
        }
        atualizarTela();
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    // ---------- ATUALIZAÇÃO VISUAL ----------
    private void atualizarCategorias() {
        cmbCategoria.removeAllItems();
        for (String categoria : gerenciador.getCategorias()) {
            cmbCategoria.addItem(categoria);
        }
    }

    private void atualizarTela() {
        Gato gato = gerenciador.getGato();
        gato.atualizarPelaData();

        lblNomeGato.setText(gato.getNome());
        lblMensagem.setText("<html><center>" + gato.getMensagem() + "</center></html>");
        barraFome.setValue(gato.getFome());
        barraFome.setString("Fome: " + gato.getFome() + "/" + Gato.FOME_MAXIMA);
        mostrarImagem(gato.getEstado());

        modeloTabela.setRowCount(0);
        tarefasExibidas = gerenciador.listarTodas();
        for (Tarefa t : tarefasExibidas) {
            modeloTabela.addRow(new Object[]{
                    t.getTitulo(),
                    t.getCategoria() != null ? t.getCategoria() : "",
                    t.getPrazo() != null ? t.getPrazo().format(FORMATO) : "-",
                    t.isConcluida() ? "Sim" : "Não"
            });
        }
    }

    private void mostrarImagem(EstadoGato estado) {
        String caminho = "src/gato_" + estado.name().toLowerCase() + ".jpg";
        ImageIcon original = new ImageIcon(caminho);
        if (original.getIconWidth() > 0) {
            Image reduzida = original.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            lblImagemGato.setIcon(new ImageIcon(reduzida));
            lblImagemGato.setText("");
        } else {
            lblImagemGato.setIcon(null); // imagem ainda não existe
            lblImagemGato.setText("🐱 (" + estado + ")");
        }
    }
}