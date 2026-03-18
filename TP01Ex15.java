/*
 * Exercício 15:
 * Entrar via teclado com o valor da cotação do dólar e uma certa quantidade de
 * dólares. Calcular e exibir o valor correspondente em Reais (R$).
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a cotação do dólar (valor de 1 dólar em Reais):");
        double cotacaoDolar = scanner.nextDouble();

        System.out.println("Digite a quantidade de dólares:");
        double quantidadeDolares = scanner.nextDouble();

        double valorEmReais = cotacaoDolar * quantidadeDolares;

        System.out.println("O valor correspondente em Reais é: R$ " + valorEmReais);

        scanner.close();
    }
}
