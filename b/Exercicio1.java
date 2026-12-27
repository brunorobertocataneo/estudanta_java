import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        final int quantidade = 10;
        long soma = 0;
        int maiorNota = Integer.MIN_VALUE;

        try (Scanner scanner = new Scanner(System.in)) {
            for (int indice = 1; indice <= quantidade; indice++) {
                System.out.println("Digite a " + indice + "° nota:");
                while (!scanner.hasNextInt()) {
                    if (!scanner.hasNext()) {
                        System.out.println("A leitura terminou antes de completar as dez notas.");
                        return;
                    }
                    scanner.next();
                    System.out.println("Digite uma nota inteira.");
                }
                int nota = scanner.nextInt();
                soma += nota;
                maiorNota = Math.max(maiorNota, nota);
            }
        }

        System.out.println("A maior nota é: " + maiorNota);
        System.out.println("A media da turma é: " + (double) soma / quantidade);
    }
}
