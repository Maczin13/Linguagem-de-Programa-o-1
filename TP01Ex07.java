/*
 * Exercício 7:
 * Calcular e exibir a média geométrica de dois valores quaisquer que serão digitados.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro valor:");
        double valor1 = scanner.nextDouble();

        System.out.println("Digite o segundo valor:");
        double valor2 = scanner.nextDouble();

        // Média geométrica = raiz quadrada de (valor1 * valor2)
        double mediaGeometrica = Math.sqrt(valor1 * valor2);

        System.out.println("A média geométrica é: " + mediaGeometrica);

        scanner.close();
    }
}
