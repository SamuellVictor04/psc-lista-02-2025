import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner nota = new Scanner(System.in);
        System.out.print("Digite a nota do 1° bimestre: ");
        int nota1 = nota.nextInt();
        System.out.print("Digite a nota do 2° bimestre: ");
        int nota2 = nota.nextInt();
        System.out.print("Digite a nota do 3° bimestre: ");
        int nota3 = nota.nextInt();
        System.out.print("Digite a nota do 4° bimestre: ");
        int nota4 = nota.nextInt();
        int media = (nota1 + nota2 + nota3 + nota4) / 4;
        System.out.println("Sua media escolar é de: " + media);

    }

}
