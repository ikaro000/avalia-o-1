package AVALIAÇÕES;

import java.util.Scanner;

public class primeiraavaliação {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        double[] notas = new double[8];

        System.out.println("--- Cálculo de Médias Escolares ---");
        System.out.println("Por favor, digite as 8 notas anuais do aluno:");


        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida. Por favor, digite um número para a nota.");
                scanner.next();
                System.out.print("Digite a nota " + (i + 1) + ": ");
            }
            notas[i] = scanner.nextDouble();
        }




        double mediaBimestre1 = (notas[0] + notas[1]) / 2;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2;


        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;


        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;



        System.out.println("\n--- Resultados ---");
        System.out.printf("1º Bimestre: %.1f%n", mediaBimestre1);
        System.out.printf("2º Bimestre: %.1f%n", mediaBimestre2);
        System.out.printf("1º Semestre: %.1f%n", mediaSemestre1);
        System.out.printf("3º Bimestre: %.1f%n", mediaBimestre3);
        System.out.printf("4º Bimestre: %.1f%n", mediaBimestre4);
        System.out.printf("2º Semestre: %.1f%n", mediaSemestre2);
        System.out.printf("Média Final: %.1f%n", mediaFinal);


        scanner.close();
    }
}