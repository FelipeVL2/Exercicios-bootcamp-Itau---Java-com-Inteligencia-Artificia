import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String codigoInformado = scanner.nextLine();
        String codigoEsperado = scanner.nextLine();
        if (codigoInformado.equals(codigoEsperado) ) {
            System.out.println("ACESSO LIBERADO");
        } else {
            System.out.println("ACESSO NEGADO");
        }
         scanner.close();
    }
}
// Compare os dois textos exatamente como foram lidos.
// Se forem identicos, exiba "ACESSO LIBERADO"; caso contrario, "ACESSO NEGADO".
// TODO: imprima o resultado da validacao em uma unica linha.
