package jogo_da_velha_n3;

import java.util.Scanner;


public class jogo_da_velha {
    //tipos das variavel
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //um vetor definido com espaço para ser usado depois com o "for" e o "ifs"
        String[][] m = {
            {" ", " ", " "}, 
            {" ", " ", " "}, 
            {" ", " ", " "}
        };
        String x = "X";
        //Não consegui de outro jeito sem o boolean
        boolean vencedor = false;
        int jogadas = 0, r1, r2, linha, coluna;
        
        
        //tela de inicio do jogo da velha
        System.out.println("\n\n----- JOGO DA VELHA -----");
        System.out.println("\n----- DEV -----");
        System.out.println("[Guilherme Silva Costa]\n\n");
        
        System.out.println("Jogador 1: X | Jogador 2: O\n");
        
        //ele vai fazer o laço ate algem ganhar ou ate o laço for menor q 9
        while (!vencedor && jogadas < 9) {
            // laco para mostrar o jogo da velha em branco
            // esse for imita um jogo da velha obs peguei esse da internet, 
            //tinha uns melhor que esse mas achei esse mais simples e não muito exagerado
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(" " + m[i][j] + " ");
                    //vai repetir 3 vezes
                    if (j < 2) System.out.print("|");
                }
                System.out.println();
                if (i < 2) System.out.println("---+---+---");
            }

            while (true) {
                System.out.println("\nVez do jogador: " + x);
                System.out.print("\nEscolha a linha (1 a 3): ");
                r1 = sc.nextInt();
                
                linha = r1 - 1;
                
                System.out.print("Escolha a coluna (1 a 3): ");
                r2 = sc.nextInt();
                
                coluna = r2 - 1;

                // if para verificar se a opção ja foi ocupada
                if (linha >= 0 && linha <= 2 && coluna >= 0 && coluna <= 2) {
                    //se o campo for fazio então comoque o "X" ou "O"
                    //se ja estiver preenchida então ele avisa com o else
                    if (m[linha][coluna] == " ") {
                        m[linha][coluna] = x;
                        break;
                        
                    } else {
                        System.out.println("Essa posição já foi jogada");
                    }
                } else {
                    System.out.println("Posição inválida! Digite valores de 1 a 3");
                }
            }
            //contar a quantidade de jogadas
            jogadas++;

            // if para verificar se á vencedor, esses if estão separado por 
            //ganho por linha coluna e diagonais
            if (
                    
                //Descobrir que tem como fazer o if assim, o senhor poderia ter ensinado ;)
                // parte do if para Linhas
                (m[0][0] == x && m[0][1] == x && m[0][2] == x) ||
                (m[1][0] == x && m[1][1] == x && m[1][2] == x) ||
                (m[2][0] == x && m[2][1] == x && m[2][2] == x) ||

                // parte do if para Colunas
                (m[0][0] == x && m[1][0] == x && m[2][0] == x) ||
                (m[0][1] == x && m[1][1] == x && m[2][1] == x) ||
                (m[0][2] == x && m[1][2] == x && m[2][2] == x) ||

                // parte do if para Diagonais
                (m[0][0] == x && m[1][1] == x && m[2][2] == x) ||
                (m[0][2] == x && m[1][1] == x && m[2][0] == x)
            ) {
                vencedor = true;
                break;
            }

            if (x == "X") {
                x = "O";
            } else {
                x = "X";
                }
            }

            // resultado mostrando o vencedor
            System.out.println("\n--- FIM DE JOGO ---");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(" " + m[i][j] + " ");
                    if (j < 2) System.out.print("|");
                }
                System.out.println();
                if (i < 2) System.out.println("---+---+---");
            }
            //if para exibir o vencedor ou de ouve empate
            if (vencedor) {
                System.out.println("\nParabens, O jogador '" + x + "' venceu!");
            } 
            
            else {
                System.out.println("\n---Deu Venha---");
            }
    }
}
