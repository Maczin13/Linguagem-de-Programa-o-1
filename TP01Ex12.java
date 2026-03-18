/*
 * Exercício 12:
 * Calcular e exibir o volume de um cone a partir dos valores da altura e do raio da
 * base que serão digitados.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a altura do cone:");
        double altura = scanner.nextDouble();

        System.out.println("Digite o raio da base do cone:");
        double raio = scanner.nextDouble();

        // Volume do cone = (1/3) * PI * r^2 * h
        double volume = (1.0 / 3.0) * Math.PI * Math.pow(raio, 2) * altura;

        System.out.println("O volume do cone é: " + volume);

        scanner.close();
    }
}
