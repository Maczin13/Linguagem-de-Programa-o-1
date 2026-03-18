/*
 * Exercício 3:
 * Calcular e exibir a área de um quadrado a partir do valor de sua diagonal que será digitado.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da diagonal do quadrado:");
        double diagonal = scanner.nextDouble();

        // A área de um quadrado pode ser calculada como (diagonal^2) / 2
        double area = (diagonal * diagonal) / 2;

        System.out.println("A área do quadrado é: " + area);

        scanner.close();
    }
}
