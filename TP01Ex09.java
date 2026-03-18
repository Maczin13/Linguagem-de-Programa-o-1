/*
 * Exercício 9:
 * Calcular e exibir a tensão de um determinado circuito eletrônico a partir dos
 * valores da resistência e corrente elétrica que serão digitados. Utilize a lei de Ohm.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor da resistência (Ohms):");
        double resistencia = scanner.nextDouble();

        System.out.println("Digite o valor da corrente elétrica (Amperes):");
        double corrente = scanner.nextDouble();

        // Lei de Ohm: Tensão (V) = Resistência (R) * Corrente (I)
        double tensao = resistencia * corrente;

        System.out.println("A tensão do circuito é: " + tensao + " Volts.");

        scanner.close();
    }
}
