/*
 * Exercício 8:
 * Sabendo que uma milha marítima equivale a um mil, oitocentos e cinquenta e
 * dois metros e que um quilômetro possui mil metros, fazer um programa para
 * converter milhas marítimas em quilômetros.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor em milhas marítimas:");
        double milhasMaritimas = scanner.nextDouble();

        // 1 milha marítima = 1852 metros
        // 1 quilômetro = 1000 metros
        // Conversão: milhasMaritimas * 1852 / 1000
        double quilometros = milhasMaritimas * 1.852;

        System.out.println(milhasMaritimas + " milhas marítimas equivalem a " + quilometros + " quilômetros.");

        scanner.close();
    }
}
