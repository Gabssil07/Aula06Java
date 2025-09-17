import java.util.Scanner;
public class Jogo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeroSecreto = 7;
        int chute;
        System.out.println("Bem-vindo ao jogo de adivinhação!");
        System.out.print("Digite seu chute (um número entre 1 e 10): ");
        chute = teclado.nextInt();
        if (chute == numeroSecreto) {
            System.out.println("Parabéns! Você acertou o número secreto!");
        } else {
            System.out.println("Que pena! O número secreto era " + numeroSecreto + ".");
        }
    }
}
