/*
 * Exercício 14:
 * Calcular e exibir o volume livre de um ambiente que contém uma esfera de raio
 * “r” inscrita em um cubo perfeito de aresta “a”. Os valores de “r “ e “a” serão
 * digitados.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o raio da esfera (r):");
        double raioEsfera = scanner.nextDouble();

        System.out.println("Digite a aresta do cubo (a):");
        double arestaCubo = scanner.nextDouble();

        // Volume do cubo = a^3
        double volumeCubo = Math.pow(arestaCubo, 3);

        // Volume da esfera = (4/3) * PI * r^3
        double volumeEsfera = (4.0 / 3.0) * Math.PI * Math.pow(raioEsfera, 3);

        // Volume livre = Volume do cubo - Volume da esfera
        double volumeLivre = volumeCubo - volumeEsfera;

        System.out.println("O volume livre do ambiente é: " + volumeLivre);

        scanner.close();
    }
}
