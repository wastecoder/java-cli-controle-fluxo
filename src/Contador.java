import java.util.Scanner;

public class Contador {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int parametro1, parametro2;

        System.out.print("Digite o primeiro parâmetro: ");
        parametro1 = scanner.nextInt();

        System.out.print("Digite o segundo parâmetro: ");
        parametro2 = scanner.nextInt();

        try {
            contar(parametro1, parametro2);
        } catch (ParametrosInvalidosException exception) {
            System.out.println(exception.getMessage());
        }

        scanner.close();
    }

    public static void contar(int inicio, int fim) throws ParametrosInvalidosException {
        if (inicio > fim) {
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior do que o primeiro");
        }

        int contagem = fim - inicio;
        for (int i = 1; i <= contagem; i++) {
            System.out.printf("Imprimindo o número %d%n", i);
        }
    }
}
