import java.util.Scanner;

public class Main {

    // Função recursiva que calcula o número de maneiras
    public static int subirEscada(int n) {

        // Casos base
        if (n == 1) {
            return 1;
        }

        if (n == 2) {
            return 2;
        }

        // Chamada recursiva
        return subirEscada(n - 1) + subirEscada(n - 2);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Recebe o número de degraus
        System.out.print("Digite o número de degraus: ");
        int n = scanner.nextInt();

        // Exibe o resultado
        System.out.println("Número de maneiras de subir: " + subirEscada(n));

        scanner.close();
    }
}