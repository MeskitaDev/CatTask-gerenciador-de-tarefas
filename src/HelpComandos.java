
/*
 * =========================================================================
 * GUIA RÁPIDO DE COMANDOS E ESTRUTURAS EM JAVA
 * =========================================================================
 *
 * -------------------------------------------------------------------------
 * 1. BÁSICO, VARIÁVEIS E ENTRADA/SAÍDA
 * -------------------------------------------------------------------------
 * // Estrutura mínima de um programa:
 * public class Main {
 *     public static void main(String[] args) {
 *         // Seu código começa aqui
 *     }
 * }
 *
 * // Tipos de variáveis principais:
 * int idade = 25;                  // Números inteiros
 * double preco = 19.99;            // Números decimais
 * boolean ativo = true;            // Verdadeiro ou falso (true / false)
 * char letra = 'A';                // Um único caractere (aspas simples)
 * String nome = "Maria";           // Texto (aspas duplas - classe String)
 *
 * // Saída de dados (imprimir no console):
 * System.out.println("Texto com quebra de linha");
 * System.out.print("Texto sem quebra de linha");
 * System.out.printf("Formatado: %s tem %d anos\n", nome, idade);
 *
 * // Entrada de dados (precisa de: import java.util.Scanner; no topo):
 * Scanner sc = new Scanner(System.in);
 * String texto = sc.nextLine();    // Lê uma linha inteira de texto
 * int numero = sc.nextInt();       // Lê um número inteiro
 * double valor = sc.nextDouble();  // Lê um número decimal
 * sc.close();                      // Boa prática: fechar o Scanner ao final
 *
 * -------------------------------------------------------------------------
 * 2. ESTRUTURAS CONDICIONAIS
 * -------------------------------------------------------------------------
 * // IF / ELSE IF / ELSE:
 * if (idade >= 18) {
 *     System.out.println("Maior de idade");
 * } else if (idade >= 12) {
 *     System.out.println("Adolescente");
 * } else {
 *     System.out.println("Criança");
 * }
 *
 * // Operadores lógicos e de comparação:
 * // == (igual), != (diferente), > (maior), < (menor), >=, <=
 * // && (E), || (OU), ! (NÃO)
 * // OBS: Para comparar Strings, use: nome.equals("Maria") (nunca ==)
 *
 * // Operador Ternário (if/else em uma linha):
 * String status = (idade >= 18) ? "Adulto" : "Menor";
 *
 * // SWITCH CASE (ótimo para menus):
 * int opcao = 1;
 * switch (opcao) {
 *     case 1:
 *         System.out.println("Opção 1 escolhida");
 *         break; // O break evita que execute os casos abaixo
 *     case 2:
 *         System.out.println("Opção 2 escolhida");
 *         break;
 *     default:
 *         System.out.println("Opção inválida");
 * }
 *
 * -------------------------------------------------------------------------
 * 3. LAÇOS DE REPETIÇÃO (LOOPS)
 * -------------------------------------------------------------------------
 * // FOR (quando você sabe quantas vezes vai repetir):
 * for (int i = 0; i < 10; i++) {
 *     System.out.println("Contador: " + i);
 * }
 *
 * // WHILE (repete enquanto a condição for verdadeira - testa antes):
 * int x = 0;
 * while (x < 5) {
 *     System.out.println(x);
 *     x++;
 * }
 *
 * // DO-WHILE (executa pelo menos uma vez - testa no final):
 * int y = 0;
 * do {
 *     System.out.println(y);
 *     y++;
 * } while (y < 5);
 *
 * // FOR-EACH (para percorrer arrays ou listas facilmente):
 * String[] frutas = {"Maçã", "Banana", "Uva"};
 * for (String f : frutas) {
 *     System.out.println(f);
 * }
 *
 * -------------------------------------------------------------------------
 * 4. FUNÇÕES (MÉTODOS EM JAVA)
 * -------------------------------------------------------------------------
 * // Método sem retorno (void) e sem parâmetros:
 * public static void exibirMensagem() {
 *     System.out.println("Olá!");
 * }
 *
 * // Método com retorno (int) e com parâmetros:
 * public static int somar(int a, int b) {
 *     return a + b;
 * }
 *
 * // Como chamar no main:
 * // exibirMensagem();
 * // int resultado = somar(5, 3);
 *
 * -------------------------------------------------------------------------
 * 5. PROGRAMAÇÃO ORIENTADA A OBJETOS (POO)
 * -------------------------------------------------------------------------
 * // Definição de uma Classe (molde):
 * public class Pessoa {
 *     // Atributos (encapsulados com private):
 *     private String nome;
 *     private int idade;
 *
 *     // Construtor (chamado ao usar 'new'):
 *     public Pessoa(String nome, int idade) {
 *         this.nome = nome;
 *         this.idade = idade;
 *     }
 *
 *     // Métodos Getters e Setters (acesso controlado):
 *     public String getNome() { return this.nome; }
 *     public void setNome(String nome) { this.nome = nome; }
 *
 *     // Método de comportamento:
 *     public void apresentar() {
 *         System.out.println("Oi, sou " + this.nome);
 *     }
 * }
 *
 * // Instanciando um Objeto (no main):
 * // Pessoa p1 = new Pessoa("João", 30);
 * // p1.apresentar();
 *
 * // Herança e Polimorfismo:
 * // public class Aluno extends Pessoa { ... } // Herda tudo de Pessoa
 * // @Override -> Sobrescreve um método da classe mãe
 *
 * -------------------------------------------------------------------------
 * 6. JANELAS COM GUI (INTERFACE GRÁFICA - SWING)
 * -------------------------------------------------------------------------
 * // Importar: import javax.swing.*;
 *
 * // Caixas de diálogo rápidas (JOptionPane - muito usado em atividades!):
 * String entrada = JOptionPane.showInputDialog("Digite seu nome:");
 * JOptionPane.showMessageDialog(null, "Olá, " + entrada + "!");
 *
 * // Criando uma Janela completa (JFrame):
 * JFrame janela = new JFrame("Título da Janela");
 * janela.setSize(400, 300);                           // Largura x Altura
 * janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Fecha o programa no X
 * janela.setLayout(null);                             // Posicionamento manual
 *
 * JButton botao = new JButton("Clique aqui");
 * botao.setBounds(100, 100, 150, 40);                 // x, y, largura, altura
 *
 * // Evento de clique no botão (Lambda):
 * botao.addActionListener(e -> {
 *     JOptionPane.showMessageDialog(janela, "Botão clicado!");
 * });
 *
 * janela.add(botao);                                  // Adiciona botão na janela
 * janela.setVisible(true);                            // Mostra a janela
 *
 * -------------------------------------------------------------------------
 * 7. PERSISTÊNCIA DE DADOS (ARQUIVOS TXT E BANCO DE DADOS)
 * -------------------------------------------------------------------------
 * // --- OPÇÃO A: Salvar e Ler Arquivos de Texto (java.io.*) ---
 * // Sempre exige bloco try-catch para tratar erros!
 *
 * // Escrever em arquivo:
 * try (BufferedWriter writer = new BufferedWriter(new FileWriter("dados.txt", true))) {
 *     writer.write("Linha salva no arquivo");
 *     writer.newLine(); // Quebra de linha
 * } catch (IOException e) {
 *     e.printStackTrace();
 * }
 *
 * // Ler de arquivo:
 * try (BufferedReader reader = new BufferedReader(new FileReader("dados.txt"))) {
 *     String linha;
 *     while ((linha = reader.readLine()) != null) {
 *         System.out.println(linha);
 *     }
 * } catch (IOException e) {
 *     e.printStackTrace();
 * }
 *
 * // --- OPÇÃO B: Banco de Dados Relacional via JDBC (java.sql.*) ---
 * // Fluxo básico de conexão e inserção:
 * String url = "jdbc:mysql://localhost:3306/meu_banco";
 * try (Connection conn = DriverManager.getConnection(url, "usuario", "senha")) {
 *     String sql = "INSERT INTO usuarios (nome) VALUES (?)";
 *     PreparedStatement stmt = conn.prepareStatement(sql);
 *     stmt.setString(1, "Carlos");
 *     stmt.executeUpdate(); // Para INSERT, UPDATE, DELETE
 *     // ResultSet rs = stmt.executeQuery(); // Para SELECT
 * } catch (SQLException e) {
 *     e.printStackTrace();
 * }
 * =========================================================================
 */