import java.util.Random;

public class Desafio {
    int[][] randomica = new int[50][50];

    public static void main(String[] args) {
        new Desafio();
    }

    Desafio() {
        randomiza();
        calculaSomaMatriz();
        calculaSomaLinha();
        calculaSomaColuna();
        calculaSomaDiagonais();
        encontraMaiorValor();
        imprimirMatriz();
    }

    public void randomiza() {
        Random rand = new Random();

        for (int i = 0; i < randomica.length; i++) {
            for (int j = 0; j < randomica[i].length; j++) {
                randomica[i][j] = rand.nextInt(1001) - 500; // Gera de -500 a +500
            }
        }
    }

    public void calculaSomaMatriz() {
        int somaTotal = 0;

        for (int i = 0; i < randomica.length; i++) {
            for (int j = 0; j < randomica[i].length; j++) {
                somaTotal += randomica[i][j];
            }
        }

        System.out.println("A soma total da matriz é: " + somaTotal);
    }

    // Soma dos elementos de cada linha
    public void calculaSomaLinha() {
        int[] somaLinhaTotal = new int[50];

        System.out.println();
        for (int i = 0; i < randomica.length; i++) {
            int somaLinha = 0;
            for (int j = 0; j < randomica[i].length; j++) {
                somaLinha += randomica[i][j];
            }
            somaLinhaTotal[i] = somaLinha;
        }

        for (int i = 0; i < somaLinhaTotal.length; i++) {
            System.out.println("A soma da linha " + i + " é: " + somaLinhaTotal[i]);
        }

        System.out.println("\n\n");
    }

    public void calculaSomaColuna() {
        int[] somaColunaTotal = new int[50];

        for (int j = 0; j < randomica[0].length; j++) {
            int somaColuna = 0;
            for (int i = 0; i < randomica.length; i++) {
                somaColuna += randomica[i][j];
            }
            somaColunaTotal[j] = somaColuna;
        }

        for (int j = 0; j < somaColunaTotal.length; j++) {
            System.out.println("A soma da coluna " + j + " é: " + somaColunaTotal[j]);
        }

        System.out.println("\n\n");
    }

    // Calcular a soma das duas diagonais
    public void calculaSomaDiagonais() {
        int somaDiagonalPrincipal = 0;
        int somaDiagonalSecundaria = 0;

        for (int i = 0; i < randomica.length; i++) {
            // Diagonal principal (i = j)
            somaDiagonalPrincipal += randomica[i][i];

            // Diagonal secundária (i + j = 49)
            somaDiagonalSecundaria += randomica[i][randomica.length - 1 - i];
        }

        System.out.println("Soma da diagonal principal: " + somaDiagonalPrincipal);
        System.out.println("Soma da diagonal secundária: " + somaDiagonalSecundaria);
    }

    // Encontrar o maior valor da Matriz e sua posição
    public void encontraMaiorValor() {
        int maiorValor = randomica[0][0];
        int linhaMaior = 0;
        int colunaMaior = 0;

        for (int i = 0; i < randomica.length; i++) {
            for (int j = 0; j < randomica[i].length; j++) {
                if (randomica[i][j] > maiorValor) {
                    maiorValor = randomica[i][j];
                    linhaMaior = i;
                    colunaMaior = j;
                }
            }
        }

        System.out.println("Maior valor da matriz: " + maiorValor);
        System.out.println("Posição: Linha " + linhaMaior + ", Coluna " + colunaMaior);
    }

    // Imprimir a Matriz
    public void imprimirMatriz() {
        System.out.println("\nMatriz 50x50:");
        for (int i = 0; i < randomica.length; i++) {
            for (int j = 0; j < randomica[i].length; j++) {
                System.out.printf("%4d ", randomica[i][j]);
            }
            System.out.println();
        }
    }
}