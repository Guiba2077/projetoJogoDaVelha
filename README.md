# ❌⭕ Jogo da Velha em Java (Terminal)

![Java](https://img.shields.io/badge/Java-Console-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=for-the-badge&logo=apachenetbeanside&logoColor=white)
![ADS](https://img.shields.io/badge/ADS-1º_Projeto-1F6FEB?style=for-the-badge)
![Data](https://img.shields.io/badge/Desenvolvido_em-Junho_2025-2EA043?style=for-the-badge)

> **Primeiro projeto da minha trajetória na faculdade de Análise e Desenvolvimento de Sistemas (ADS).**  
> Desenvolvido em **junho de 2025** como atividade final de programação em Java. O código original foi preservado para registrar o ponto de partida da minha evolução como desenvolvedor.

---

## 📖 Contexto da Atividade

Projeto criado para a **Atividade Final (N3)** da disciplina de programação em Java.

O desafio propunha o seguinte cenário: uma desenvolvedora de jogos educacionais queria criar uma coleção de jogos simples, leves e interativos por **terminal de texto** (sem mouse ou interface gráfica), voltados para dispositivos de baixo desempenho em comunidades com acesso limitado à tecnologia, com o objetivo de estimular lógica e estratégia entre jovens.

O primeiro jogo proposto foi o clássico **Jogo da Velha** para dois jogadores no console, usando **matriz 3x3** e entrada pelo teclado.

---

## ✅ Funcionalidades

- **Dois jogadores locais** alternando turnos com os símbolos `X` (Jogador 1) e `O` (Jogador 2).
- **Tabuleiro em matriz `3x3`** exibido no terminal após cada jogada.
- **Entrada de coordenadas pelo teclado** com linhas e colunas de `1` a `3` (convertidas internamente para índices `0` a `2`).
- **Validação de jogadas:**
  - Impede jogar em casas já ocupadas;
  - Bloqueia coordenadas fora do intervalo de `1` a `3` e pede uma nova entrada sem passar a vez.
- **Verificação automática de vitória** nas 3 linhas, 3 colunas e 2 diagonais.
- **Detecção de empate** quando todas as 9 posições são preenchidas sem vencedor.
- **Exibição do resultado final** com o tabuleiro completo e a mensagem de vitória ou empate.

---

## 🛠️ Tecnologias e Conceitos Utilizados

- **Linguagem:** Java (`java.util.Scanner`, sem bibliotecas externas)
- **IDE:** Apache NetBeans (estrutura padrão de projeto gerada pela IDE com `pom.xml`)
- **Conceitos praticados:**
  - Matrizes bidimensionais (`String[][]`)
  - Laços de repetição (`while` e `for` aninhados) e controle de fluxo (`break`)
  - Estruturas condicionais (`if / else`) e operadores lógicos (`&&`, `||`, `!`)
  - Controle de estado da partida (alternância de turnos, contador de jogadas e variável booleana de vitória)
  - Entrada e validação de dados via console

---

## 📂 Estrutura do Projeto

```text
projetoJogoDaVelha/
├── pom.xml                                      # Arquivo de projeto gerado pelo NetBeans
├── README.md                                    # Documentação do repositório
└── src/
    └── main/
        └── java/
            └── jogo_da_velha_n3/
                └── jogo_da_velha.java           # Código principal do Jogo da Velha
```

---

## ▶️ Como Executar

### Pré-requisitos

- **JDK** instalado (o `pom.xml` gerado pelo NetBeans está configurado para o Java 24, mas o código usa apenas recursos básicos da linguagem e compila em qualquer JDK 8+).

### Opção 1: Pelo Apache NetBeans

1. Clone o repositório e abra a pasta do projeto no **NetBeans**.
2. Abra o arquivo `src/main/java/jogo_da_velha_n3/jogo_da_velha.java`.
3. Execute o arquivo diretamente pela IDE (`Shift + F6` / *Run File*).

### Opção 2: Direto pelo terminal (`javac` e `java`)

Funciona em qualquer versão do JDK sem precisar da IDE:

```bash
# 1. Clone o repositório
git clone https://github.com/Guiba2077/projetoJogoDaVelha.git
cd projetoJogoDaVelha

# 2. Compile o código-fonte
javac -d out src/main/java/jogo_da_velha_n3/jogo_da_velha.java

# 3. Execute o jogo
java -cp out jogo_da_velha_n3.jogo_da_velha
```

---

## 💻 Exemplo de Execução no Terminal

```text
----- JOGO DA VELHA -----

----- DEV -----
[Guilherme Silva Costa]


Jogador 1: X | Jogador 2: O

   |   |   
---+---+---
   |   |   
---+---+---
   |   |   

Vez do jogador: X

Escolha a linha (1 a 3): 1
Escolha a coluna (1 a 3): 1
 X |   |   
---+---+---
   |   |   
---+---+---
   |   |   

Vez do jogador: O

Escolha a linha (1 a 3): 2
Escolha a coluna (1 a 3): 2
...

--- FIM DE JOGO ---
 X | X | X 
---+---+---
 O | O |   
---+---+---
   |   |   

Parabens, O jogador 'X' venceu!
```

---

## 👤 Autor

Desenvolvido por **Guilherme Silva Costa** em **junho de 2025** durante a graduação em Análise e Desenvolvimento de Sistemas (ADS).

- **GitHub:** [@Guiba2077](https://github.com/Guiba2077)
