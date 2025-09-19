import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu primeiro número: ");
        int numero1 = scanner.nextInt();
        System.out.print("Digite seu segundo número: ");
        int numero2 = scanner.nextInt();
        int soma = numero1 + numero2;
        System.out.println("A soma é: " + soma);
        int subtracao = numero1 - numero2;
        System.out.println("A subtração é: " + subtracao);
        int multiplicacao = numero1 * numero2;
        System.out.println("A multiplicação é: " + multiplicacao);
    }
}
