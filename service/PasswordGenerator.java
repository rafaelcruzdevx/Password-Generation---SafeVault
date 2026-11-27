import java.util.Scanner;
import java.security.SecureRandom;

public class PasswordGenerator {

    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String MAIUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String SIMBOLOS = "@#$%&*/";
    private static final String NUMEROS = "0123456789";

    public static String gerarSenha(int tamanho) {
        if (tamanho <= 0) {
            throw new IllegalArgumentException("O tamanho deve ser maior que zero.");
        }

        StringBuilder password = new StringBuilder();
        String raffle = MAIUSCULAS + MINUSCULAS + SIMBOLOS + NUMEROS;
        SecureRandom random = new SecureRandom();

        for (int i = 0; i < tamanho; i++) {
            int indice = random.nextInt(raffle.length());
            password.append(raffle.charAt(indice));
        }

        return password.toString();
    }

    public static void main(String[] args) {

        Scanner gerador = new Scanner(System.in);

        System.out.println("Digite o tamanho da senha:");

        int tamanho = gerador.nextInt();

        if (tamanho <= 0) {
            System.out.println("Erro: o tamanho deve ser maior que zero.");
            return;
        }

        String password = gerarSenha(tamanho);
        System.out.println("Gerado!!");
        System.out.println(password);
    }
}
