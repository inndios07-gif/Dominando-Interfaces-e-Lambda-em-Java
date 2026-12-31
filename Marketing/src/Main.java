import java.util.Scanner;
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int option;
        Mensagem mensagem = null;
        while (true) {
            System.out.println("Escolha a opção do envio de mensagem");
            System.out.println("1 - SMS");
            System.out.println("2 - E-mail");
            System.out.println("3 - Redes Sociais");
            System.out.println("4 - WhatsApp");
            System.out.println("5 - Sair do programa");
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Digite um número de 1 a 5.");
                continue;
            }
            if (option == 1) {
                mensagem = enviarSms();
            } else if (option == 2) {
                mensagem = enviarEmail();
            } else if (option == 3) {
                mensagem = enviarRedeSocial();
            } else if (option == 4) {
                mensagem = enviarWhats();
            } else if (option == 5) {
                break;
            } else {
                System.out.println("Função inválida");
                continue;
            }
            System.out.println(mensagem.getMensagem());
        }
    }
    private static Mensagem enviarSms() {
        System.out.println("Informe o número do cliente: ");
        var telefone = Integer.parseInt(scanner.nextLine().trim());
        System.out.println("Informe a mensagem: ");
        var msgSms = scanner.nextLine();
        return new Sms(msgSms,telefone);
    }
    private static Mensagem enviarRedeSocial() {
        System.out.println("Informe a Rede Social: ");
        var social = scanner.nextLine();
        System.out.println("Informe a mensagem: ");
        var msgRede = scanner.nextLine();
        return new redesSociais(social, msgRede);
    }
    private static Mensagem enviarEmail() {
        System.out.println("Informe o E-mail:");
        var email = scanner.nextLine();
        System.out.println("Informe a mensagem: ");
        var msgEmail = scanner.nextLine();
        return new Email(email, msgEmail);
    }
    private static Mensagem enviarWhats() {
        System.out.println("Informe o número de envio:");
        var numero = Integer.parseInt(scanner.nextLine().trim());
        System.out.println("Informe a mensagem: ");
        var whats = scanner.nextLine();
        return new WhatsApp(whats, numero);
    }
}