/*
 * Exercício 2:
 * Calcular e exibir a área de um quadrado, a partir do valor de sua aresta que será digitado.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da aresta do quadrado:");
        double aresta = scanner.nextDouble();

        double area = aresta * aresta;

        System.out.println("A área do quadrado é: " + area);

        scanner.close();
    }
}
