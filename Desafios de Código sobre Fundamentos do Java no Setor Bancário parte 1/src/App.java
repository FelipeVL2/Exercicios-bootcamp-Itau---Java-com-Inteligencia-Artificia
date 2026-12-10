import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String operacao = scanner.nextLine();
        boolean operacaoValida = false;
        if (operacao.equals("DEPOSITO")|| operacao.equals("SAQUE") || operacao.equals("TRANSFERENCIA")){
            operacaoValida = true;
        }
        System.out.println(operacaoValida ? "VALID" : "INVALID");
    scanner.close();
    }
}
// A validacao deve ser exata, respeitando maiusculas e minusculas.
// Compare a entrada com os tres codigos permitidos.
// TOD: atualize a variavel operacaoValida para true se a operacao for DEPOSITO, SAQUE ou TRANSFERENCIA.