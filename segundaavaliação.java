package AVALIAÇÕES;

import java.util.InputMismatchException;
import java.util.Scanner;

public class segundaavaliação {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double celsius = 0.0;
        boolean entradaValida = false;

        System.out.println("--- Conversor de Temperaturas ---");
        System.out.println("Este programa converte Celsius para Fahrenheit e Kelvin.");


        while (!entradaValida) {
            System.out.print("Digite a temperatura em Celsius (°C): ");
            try {
                celsius = scanner.nextDouble();
                entradaValida = true;
            } catch (InputMismatchException e) {

                System.out.println("Entrada inválida. Por favor, digite um número para a temperatura.");
                scanner.next();
            }
        }




        double fahrenheit = (celsius * 9.0 / 5.0) + 32;


        double kelvin = celsius + 273.15;

        // Exibição dos Resultados

        System.out.println("\n--- Resultados da Conversão ---");
        System.out.printf("Temperatura em Celsius: %.1f °C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.1f °F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin); // Kelvin geralmente usa 2 casas decimais


        scanner.close();
    }
}