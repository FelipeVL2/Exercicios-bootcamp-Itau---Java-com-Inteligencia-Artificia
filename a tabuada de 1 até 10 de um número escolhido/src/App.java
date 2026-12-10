import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (var scanner = new Scanner(System.in)) {
            System.out.println("Informe um número de 1 a 10");
            while (!scanner.hasNextInt()) {
                System.out.println("Informe somente números inteiros entre 1 e 10");
                scanner.next();
            }
            var value1 = scanner.nextInt();
            while (value1 <= 0 || value1 >= 11) {
                System.out.println("Informe um número inteiro entre 1 e 10");
                while (!scanner.hasNextInt()) {
                    System.out.println("Informe somente números inteiros entre 1 e 10");
                    scanner.next();
                }
                value1 = scanner.nextInt();
            }
            System.out.printf("A tabuada de %s é\n", value1);
            for (var i = 1; i <= 10; i++)
                System.out.println(value1 + " * " + i + " = " + (value1 * i));
        }
    }
}
