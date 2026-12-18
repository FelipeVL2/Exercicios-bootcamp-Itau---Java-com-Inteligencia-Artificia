import java.util.Scanner;

public class App {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args)  {
        int option;
        Figure figure;
        while(true){
        System.out.println("====Escolha uma figura====");
        System.out.println("1-Quadrado");
        System.out.println("2-Retangulo");
        System.out.println("3-Circulo");
        System.out.println("4-Fechar o programa");
        option = scanner.nextInt();
        if (option == 1){ 
            figure = createSquare();
        }else if (option == 2){ 
            figure = createRectangle();
        }  else if (option == 3){
            figure = createCircle();
        }else if(option == 4){
            System.out.println("==Fechando o programa==");
            break;
            
        }else{
            System.out.println("Opção inválida");
            continue;
        }     
        System.out.println("A área é " + figure.getArea());
        
        }
        scanner.close();
    }

    private static Figure createSquare() {
        System.out.println("Fale o tamanho do lado");
        var side = scanner.nextDouble();
        return new Square(side);
    }

    private static Figure createRectangle() {
        System.out.println("Fale o tamanho da base");
        var base = scanner.nextDouble();
        System.out.println("Fale o tamanho da altura");
        var hight = scanner.nextDouble();
        return new Rectangle(base, hight);
    }
    private static Figure createCircle() {
        System.out.println("Fale o tamanho do raio");
        var radius = scanner.nextDouble();
        return new Circle(radius);
    }
}
