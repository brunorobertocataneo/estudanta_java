import java.util.Scanner;

public class calculadora {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, y;
        String resultado = "";

        System.out.println("Digite o 1° número inteiro: ");
        x = sc.nextInt();

        System.out.println("Digite o 2° número inteiro: ");
        y = sc.nextInt();
        boolean valida;
        do {
            System.out.println("Qual operacao matematica deseja realizar?(+, -, *, /)");
            if (!sc.hasNext()) {
                System.out.println("Entrada encerrada sem uma operação válida.");
                sc.close();
                return;
            }
            String operacao = sc.next();
            valida = true;

            switch  (operacao) {
                case "+":
                    resultado = Long.toString((long) x + y);
                    break;
                case "-":
                    resultado = Long.toString((long) x - y);
                    break;
                case "*":
                    resultado = Long.toString((long) x * y);
                    break;
                case "/":
                    if (y == 0) {
                        System.out.println("Não é possível dividir por zero. Escolha outra operação.");
                        valida = false;
                        break;
                    }
                    resultado = Double.toString((double) x / y);
                    break;
                default:
                    System.out.println("Operação inválida. Tente novamente");
                    valida = false;
            }
        } while (!valida);

        System.out.println("O resultado da operacao e: " + resultado);
        sc.close();
    }
}

