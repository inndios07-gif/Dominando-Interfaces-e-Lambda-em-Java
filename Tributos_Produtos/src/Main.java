import java.util.Scanner;


public class Main {
    private static final Scanner scanner = new Scanner(System.in);


    public static void main(String[] args){
        int option;
        Produto produto =null;
        while (true) {
            System.out.println("\nEscolha o tipo de produto:");
            System.out.println("1 - Alimentação (1%)");
            System.out.println("2 - Saúde e bem estar (1,5%)");
            System.out.println("3 - Vestuário (2,5%)");
            System.out.println("4 - Cultura (4%)");
            System.out.println("5 - Sair do Programa");

            option = scanner.nextInt();

            if (option == 1) {
                produto = calcularAlimentacao();
            } else if (option == 2) {
                produto = calcularSaude();
            }else if (option == 3) {
                produto= calcularVestuario();
            } else if (option == 4) {
                produto = calcularCultura();
            } else if (option == 5) {
                break;
            } else {
                System.out.println("Função inválida");
                continue;
            }

            System.out.println(produto.getMcalcular());
        }
    }
    private static Produto calcularAlimentacao() {
        System.out.println("Informe o nome do Produto: ");
        var nome= scanner.next();
        System.out.println("Informe o nome do Valor: ");
        var valor= scanner.nextDouble();
        return new Alimentacao(nome,valor);
    }

    private static Produto calcularSaude() {
        System.out.println("Informe o nome do Produto: ");
        var nome= scanner.next();
        System.out.println("Informe o nome do Valor: ");
        var valor= scanner.nextDouble();
        return new SaudeBemEstar(nome,valor);
    }

    private static Produto calcularVestuario() {
        System.out.println("Informe o nome do Produto: ");
        var nome= scanner.next();
        System.out.println("Informe o nome do Valor: ");
        var valor= scanner.nextDouble();
        return new Vestuario(nome,valor);
    }

    private static Produto calcularCultura() {
        System.out.println("Informe o nome do Produto: ");
        var nome= scanner.next();
        System.out.println("Informe o nome do Valor: ");
        var valor= scanner.nextDouble();
        return new Cultura(nome,valor);
    }

}
