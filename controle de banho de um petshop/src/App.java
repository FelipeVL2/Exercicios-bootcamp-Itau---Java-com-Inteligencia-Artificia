import java.util.Scanner;

public class App {
    private final static Scanner scanner = new Scanner(System.in);
    private final static BathingSystem bathingSystem = new BathingSystem();

    public static void main(String[] args) {
        scanner.useDelimiter("\\r");
        try (var scanner = new Scanner(System.in)) {
            var option = -1;
            do {
                System.out.println("====Escolha uma das opções=====");
                System.out.println("0- SAIR\n==================");
                System.out.println("1- Dar banho no pet\n==================");
                System.out.println("2- Abastecer a máquina de água\n==================");
                System.out.println("3- Abastecer a máquina de shampoo\n==================");
                System.out.println("4- Verificar a água da máquina\n==================");
                System.out.println("5- Verificar o shampoo da máquina\n==================");
                System.out.println("6- Verificar se tem pet no banho\n==================");
                System.out.println("7- Colocar pet na maquina\n==================");
                System.out.println("8- Retirar pet da máquina\n==================");
                System.out.println("9- Limpar maquina");
                option = scanner.nextInt();

                switch (option) {
                    case 0 -> System.exit(0);
                    case 1 -> bathingSystem.takeAShower();
                    case 2 -> setWater();
                    case 3 -> setShampoo();
                    case 4 -> verifyWater();
                    case 5 -> verifyShampoo();
                    case 6 -> checkIfHasPetInBathSystem();
                    case 7 -> setPetInBathSystem();
                    case 8 -> bathingSystem.removePet();
                    case 9 -> bathingSystem.washTheMAchine();
                    default -> System.out.println("Opção inválida");
                }
            } while (true);
        }

    }

    private static void setWater() {
        System.out.println("Verificando a áqua");
        bathingSystem.addWater();
    }

    private static void setShampoo() {
        System.out.println("Verificando o shampoo");
        bathingSystem.addShampoo();
    }

    private static void verifyWater() {
        var amont = bathingSystem.getWater();
        System.out.println("A máquina tem " + amont + "  Litro(s) de áqua");
    }

    private static void verifyShampoo() {
        var amont = bathingSystem.getShampoo();
        System.out.println("A máquina tem " + amont + "  Litro(s) de shampoo");
    }

    private static void checkIfHasPetInBathSystem() {
        var hasPet = bathingSystem.hasPet();
        System.out.println(hasPet ? "Tem pet na máquina" : "  Não tem pet na máquina");

    }

    public static void setPetInBathSystem() {
        var name = "";
        while (name == null || name.isEmpty()) {
            System.out.println("Informe o nome do seu pet");
            name = scanner.next();
        }
        var pet = new Pet(name);
        bathingSystem.setPet(pet);
    }

    public void getPetFromMachine() {
        bathingSystem.removePet();
    }
}