import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8]; // Array para armazenar 8 notas
        double[] mediasBimestrais = new double[4]; // Array para armazenar 4 médias bimestrais
        double[] mediasSemestrais = new double[2]; // Array para armazenar 2 médias semestrais
        double mediaFinal;

        // Leitura das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias bimestrais (cada 2 notas formam um bimestre)
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i*2] + notas[i*2 + 1]) / 2;
        }

        // Cálculo das médias semestrais (cada 2 bimestres formam um semestre)
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibição dos resultados
        System.out.println("\nPráticas:");
        System.out.println("1º Bimestre: " + mediasBimestrais[0]);
        System.out.println("2º Bimestre: " + mediasBimestrais[1]);
        System.out.println("1º Semestre: " + mediasSemestrais[0]);
        System.out.println("----------------------");
        System.out.println("3º Bimestre: " + mediasBimestrais[2]);
        System.out.println("4º Bimestre: " + mediasBimestrais[3]);
        System.out.println("2º Semestre: " + mediasSemestrais[1]);
        System.out.println("-----------------------");
        System.out.println("Média Final: " + mediaFinal);

        sc.close();
    }
}
