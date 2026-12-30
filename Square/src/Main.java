import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option;
        GeometricFomr geometricFomr =null;
        while (true) {
            System.out.println("Escolha a Forma Geométrica para calcular a área.");
            System.out.println("1 - Quadrado");
            System.out.println("2 - Retângulo");
            System.out.println("3 - Círculo");
            System.out.println("4 - Sair do programa");

            option = scanner.nextInt();

            if (option == 1) {
                geometricFomr= createSquare();
            } else if (option == 2) {
                geometricFomr = createRectangle();
            }else if (option == 3) {
                geometricFomr = createCircle();
            } else if (option == 4) {
                break;
            } else {
                System.out.println("Função inválida");
                continue;
            }
            System.out.println("A o resultado do cálculo da área foi de " + geometricFomr.getArea());
        }
    }
    private static GeometricFomr createSquare() {
        System.out.println("Infome dos lados");
        var side = scanner.nextDouble();
        return new Square(side);
    }

    private static GeometricFomr createRectangle() {
         System.out.println("Infome a base: ");
          var base= scanner.nextDouble();
          System.out.println("Infome a altura: ");
          var height = scanner.nextDouble();
          return new Rectangle(height, base);
    }

    private static GeometricFomr createCircle() {
          System.out.println("Infome o raio");
          var radius = scanner.nextDouble();
          return new Circle(radius);
    }



}