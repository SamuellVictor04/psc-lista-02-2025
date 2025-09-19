import java.util.Scanner;
public class Exercicio4 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite o preço da gasolina: ");
        float precoLitro = ler.nextFloat();
        System.out.print("Qual valor deseja colocar no carro? R$ ");
        float valor = ler.nextFloat();
        double total = valor / precoLitro;
        System.out.print(String.format("Minha chefia, deu " + total + "L de gasolina no carro"));
    }
}