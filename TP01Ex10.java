/*
 * Exercício 10:
 * Entrar via teclado com o valor de uma temperatura em graus Celsius, calcular e
 * exibir sua temperatura equivalente em Fahrenheit.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a temperatura em graus Celsius:");
        double celsius = scanner.nextDouble();

        // Fórmula de conversão: F = C * 1.8 + 32
        double fahrenheit = celsius * 1.8 + 32;

        System.out.println("A temperatura em Fahrenheit é: " + fahrenheit);

        scanner.close();
    }
}
