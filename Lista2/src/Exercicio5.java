import java.util.Scanner;

public class Exercicio5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float precoAlemanha;
        int pessoasAlemanha;
        float precoPortugal;
        int pessoasPortugal;
        float precoItalia;
        int pessoasItalia;
        System.out.print("Qual o preço da passagem para Alemanha:");
        precoAlemanha = scanner.nextFloat();
        System.out.print("Quantidade de passoas que compraram passagem para Alemanha:");
        pessoasAlemanha = scanner.nextInt();
        System.out.print("Qual o preço da passagem para Portugal:");
        precoPortugal = scanner.nextFloat();
        System.out.print("Quantidade de passoas que compraram passagem para Portugal:");
        pessoasPortugal = scanner.nextInt();
        System.out.print("Qual o preço da passagem para Itália:");
        precoItalia = scanner.nextFloat();
        System.out.print("Quantidade de passoas que compraram passagem para Itália:");
        pessoasItalia = scanner.nextInt();
        double valorTotalViagem = (precoAlemanha * pessoasAlemanha) + (precoPortugal * pessoasPortugal) + (precoItalia * pessoasItalia);
        int totalPessoas = pessoasAlemanha + pessoasPortugal + pessoasItalia;
        System.out.println("O valor total da viagem é: €" + valorTotalViagem);
        System.out.println("A quantidade total de pessoas que visitarão os 03 destinos é: " + totalPessoas);
        ;
    }
}

