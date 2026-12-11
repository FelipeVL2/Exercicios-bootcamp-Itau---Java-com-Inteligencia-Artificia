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

/* Outras opções para o código não quebrar ao colocar uma letra 
import java.util.Scanner;

#Primeira opção
public class main {


  public static void main(String[] args) {
    var clear = false;
    var scanner = new Scanner(System.in);


    do {
        if(clear) scanner.next();
        clear = true;
        System.out.println("Informe um número de 1 a 10");
    } while (!scanner.hasNextInt());
    var value1 = scanner.nextInt();


    System.out.printf("A tabuada de %s é\n", value1);
    for (var i = 1; i <= 10; i++)
        System.out.println(value1 + " * " + i + " = " + (value1 * i));
  }
} 

#Segunda opção 

ódigo:



import java.util.Scanner;



public class Main {

    public static void main(String[] args) {

        // Variaveis de controle

        int controle = 0; // Se o número for diferente de -1 o loop continua rodando

        var scanner = new Scanner(System.in);

        var input = ""; // input do scanner

        Integer value; // valor de entrada do scanner tratado


        while (controle != -1) {

            System.out.println("\n\nInforme um número inteiro entre 1 e 10");

            input = scanner.nextLine().trim();


            if (!(input.matches("-?\\d+"))) {

                System.out.println("\n======================================\nAviso: Digite apenas números inteiros!\n======================================");

            } else {

                value = Integer.valueOf(input);

                // Se o valor de controle for igual a -1 então ele sai do loop e exibe o resultado

                if (value <= 10 && value >= 1) {

                    controle = -1;
                }
            }
        }
        System.out.printf("A tabuada de %s é\n", input);

        for (var i = 1; i <= 10; i++)

            System.out.println(input + " * " + i + " = " + (Integer.valueOf(input) * i));

        scanner.close();
    }
}
*/