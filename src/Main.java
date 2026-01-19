import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static final String WELCOME_TEXT = "Bem-Vindo ao AvaliaLab";

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        UUID uuid = UUID.randomUUID();

        System.out.println(WELCOME_TEXT);

        System.out.println("Digite seu nome:");
        var name = scanner.next();

        System.out.println("Digite sua idade:");
        var age = scanner.nextInt();

        String status = age >= 18 ? "Parabéns!! Sua participação com time será essencial!\nSeu uuid: \n" + uuid.toString() + "\n" : "Aguarde completar a maior idade e tente novamente \n";
        System.out.printf(status + "Olá: %s Idade: %s \n", name, age);
    }
}