/*
 * Exercício 5:
 * Calcular e exibir o volume de uma esfera a partir do valor de seu diâmetro que será digitado.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o diâmetro da esfera:");
        double diametro = scanner.nextDouble();

        double raio = diametro / 2;
        // Volume da esfera = (4/3) * PI * r^3
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);

        System.out.println("O volume da esfera é: " + volume);

        scanner.close();
    }
}
