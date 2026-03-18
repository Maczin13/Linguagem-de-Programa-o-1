/*
 * Exercício 17:
 * Entrar via teclado com dois valores quaisquer “X” e “Y”. Calcular e exibir o
 * cálculo XY (“X” elevado a “Y”). Pesquisar as funções Exp e Ln.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor de X (base):");
        double x = scanner.nextDouble();

        System.out.println("Digite o valor de Y (expoente):");
        double y = scanner.nextDouble();

        // Calcular X elevado a Y
        double resultado = Math.pow(x, y);

        System.out.println(x + " elevado a " + y + " é: " + resultado);

        scanner.close();
    }
}
