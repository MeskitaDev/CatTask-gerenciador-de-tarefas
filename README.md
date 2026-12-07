# 🐱 Gerenciador de Tarefas com Gatinho

Aplicação desktop desenvolvida em **Java** com interface gráfica (**Swing**) e persistência de dados em arquivo **CSV**. O sistema une a organização de tarefas diárias (CRUD completo) a uma mecânica de gamificação: conforme o usuário conclui suas atividades, ele alimenta e cuida de um gatinho virtual.

---

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como trabalho final da disciplina, integrando os seguintes conceitos de programação em Java:
- Programação Orientada a Objetos (encapsulamento, construtores sobrecarregados, `Enum`, modularização em pacotes);
- Estruturas condicionais e laços de repetição;
- Interface Gráfica com Java Swing (`JFrame`, `JTable`, `JComboBox`, `JCheckBox`, `JProgressBar`, `JOptionPane`);
- Persistência de dados em arquivo `.csv` utilizando `java.nio.file`.

---

## ✨ Funcionalidades

### 1. Gerenciamento de Tarefas (CRUD Completo)
- **Adicionar (Create):** Cadastro de novas tarefas com título (validação contra campo vazio), categoria e prazo opcional (`dd/MM/aaaa`).
- **Listar (Read):** Exibição de todas as tarefas cadastradas em uma tabela interativa (`JTable`) mostrando título, categoria, prazo e status de conclusão.
- **Atualizar (Update):** Edição de título, categoria e prazo de tarefas existentes ao selecioná-las na tabela, além da opção de marcar a tarefa como concluída.
- **Remover (Delete):** Exclusão de tarefas com caixa de confirmação para evitar remoções acidentais.
- **Categorias Personalizadas:** Possibilidade de criar novas categorias dinamicamente pela interface (`+`).

### 2. Mecânica do Pet Virtual (Gatinho)
- **Alimentação por Produtividade:** Cada tarefa concluída reduz o nível de fome do gatinho e incrementa o contador de tarefas do dia.
- **Passagem do Tempo:** Ao abrir o aplicativo, o sistema verifica a data da última interação; caso tenham se passado dias sem atividades, a fome do gatinho aumenta proporcionalmente.
- **Estados e Reações (`EstadoGato`):** O gatinho muda de imagem, barra de status e mensagem conforme sua condição:
  - `FAMINTO`: Quando fica muito tempo sem receber comida (tarefas concluídas).
  - `NORMAL`: Estado intermediário, incentivando o usuário a realizar tarefas.
  - `SATISFEITO`: Quando está bem alimentado.
  - `CHEIO`: Ao ultrapassar o limite diário de tarefas, avisando o usuário que é hora de descansar.

### 3. Persistência de Dados
- Todas as alterações (tarefas, categorias e estado atual do gatinho) são salvas automaticamente em um arquivo `.csv` (`save/dados.csv`), mantendo o progresso entre execuções.

---

## 📁 Estrutura de Pacotes

```text
Gerenciador-tarefas-java/
├── gui/
│   └── JanelaPrincipal.java      # Interface gráfica (Swing) e eventos de tela
├── main/
│   └── Main.java                 # Ponto de entrada da aplicação
├── modelo/
│   ├── EstadoGato.java           # Enum com os estados de humor/fome do pet
│   ├── Gato.java                 # Regras de fome, passagem de dias e mensagens
│   ├── GerenciadorTarefas.java   # Regras de negócio, categorias e operações CRUD
│   └── Tarefa.java               # Modelo e validações da entidade Tarefa
├── save/
│   ├── ArmazenamentoCsv.java     # Leitura e gravação dos dados em arquivo CSV
│   └── dados.csv                 # Arquivo gerado automaticamente com os dados salvos
└── src/
    ├── gato_cheio.jpg            # Sprites visuais de cada estado do gatinho
    ├── gato_faminto.jpg
    ├── gato_normal.jpg
    └── gato_satisfeito.jpg
```

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
- **Java JDK 17** ou superior instalado.
- Uma IDE Java (como **VS Code** com *Extension Pack for Java*, IntelliJ IDEA ou Eclipse).

### Passo a passo pela IDE (Recomendado)
1. Clone este repositório ou baixe os arquivos:
   ```bash
   git clone https://github.com/SEU-USUARIO/Gerenciador-tarefas-java.git
   ```
2. Abra a pasta do projeto na sua IDE (ex: **VS Code**).
3. Navegue até o arquivo `main/Main.java`.
4. Clique em **Run** (ou pressione `F5`) para iniciar a aplicação.

### Passo a passo pelo Terminal
1. Abra o terminal na pasta raiz do projeto (`Gerenciador-tarefas-java`).
2. Compile os arquivos Java:
   ```bash
   javac -d bin main/*.java gui/*.java modelo/*.java save/*.java
   ```
3. Execute a classe principal:
   ```bash
   java -cp bin main.Main
   ```

---

## 🛠️ Tecnologias Utilizadas

- **Java** (Standard Edition)
- **Java Swing** (Interface Gráfica)
- **Java NIO / Time API** (`LocalDate`, `ChronoUnit`, `Files`)
