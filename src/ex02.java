import java.util.Random;
import java.util.Scanner;

public class ex02 {
    static void main() {
        Random random = new Random();
        int[][] m = new int[10][10];
        int maior = Integer.MIN_VALUE;

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                m[i][j] = random.nextInt(0,1000);
                if(m[i][j] > maior) {
                    maior = m[i][j];
                }
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("Maior valor = " + maior);

        // imprimir a localização do maior valor
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                if(m[i][j] == maior) {
                    System.out.println("Linha = " + (i + 1) + ", Coluna = " + (j + 1));
                }
            }
        }
    }
}
