/*
 * Exercício 18:
 * Entrar via teclado com o valor de cinco produtos. Após as entradas, digitar um
 * valor referente ao pagamento da somatória destes valores. Calcular e exibir o troco
 * que deverá ser devolvido.
 *
 * Alunos: Marcos Daniel Tartaglione dos Santos Andrade e Arthur Reis de Oliveira
 */

import java.util.Scanner;

public class TP01Ex18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalProdutos = 0;

        System.out.println("Digite o valor do primeiro produto:");
        totalProdutos += scanner.nextDouble();

        System.out.println("Digite o valor do segundo produto:");
        totalProdutos += scanner.nextDouble();

        System.out.println("Digite o valor do terceiro produto:");
        totalProdutos += scanner.nextDouble();

        System.out.println("Digite o valor do quarto produto:");
        totalProdutos += scanner.nextDouble();

        System.out.println("Digite o valor do quinto produto:");
        totalProdutos += scanner.nextDouble();

        System.out.println("O valor total dos produtos é: R$ " + totalProdutos);

        System.out.println("Digite o valor pago:");
        double valorPago = scanner.nextDouble();

        double troco = valorPago - totalProdutos;

        System.out.println("O troco a ser devolvido é: R$ " + troco);

        scanner.close();
    }
}
