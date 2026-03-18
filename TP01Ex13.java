/*
 * Exercício 13:
 * Calcular e exibir a velocidade final (em km/h) de um automóvel, a partir dos
 * valores da velocidade inicial (em m/s), da aceleração (m/s²) e do tempo de percurso
 * (em s) que serão digitados.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a velocidade inicial (em m/s):");
        double velocidadeInicial_ms = scanner.nextDouble();

        System.out.println("Digite a aceleração (em m/s²):");
        double aceleracao_ms2 = scanner.nextDouble();

        System.out.println("Digite o tempo de percurso (em s):");
        double tempo_s = scanner.nextDouble();

        // Velocidade final (m/s) = velocidade inicial (m/s) + (aceleração (m/s²) * tempo (s))
        double velocidadeFinal_ms = velocidadeInicial_ms + (aceleracao_ms2 * tempo_s);

        // Converter para km/h: 1 m/s = 3.6 km/h
        double velocidadeFinal_kmh = velocidadeFinal_ms * 3.6;

        System.out.println("A velocidade final do automóvel é: " + velocidadeFinal_kmh + " km/h.");

        scanner.close();
    }
}
