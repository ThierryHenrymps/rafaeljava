import java.util.Scanner;

public class Rodrigao {
    public static void main(String[] args){
        int numero = 10;

        System.out.println("O numero e: " + numero);
        System.out.println("O numero +1 e: " + (numero + 1));

        Scanner in = new Scanner(System.in);

        System.out.print("Digite seu nome completo: ");
        String nome = in.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = in.nextInt();

        System.out.println("Nome: " + nome + "Idade: " + idade);

        in.close();
    }
}