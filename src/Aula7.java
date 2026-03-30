import java.util.Scanner;
public class Aula7 {
    public static void main(String[]agrs){
        Scanner input = new Scanner(System.in);
        System.out.println("Qual e seu primeiro nome?");
        String primeiroNome = input.next();

        System.out.println("Qual seu ultimo nome?");
        String ultimoNome = input.next();

        System.out.println("Qual sua idade?");
        int idade = input.nextInt();

        System.out.println("ola"+primeiroNome+ ""+ultimoNome + "de"+idade+"anos");
        input.close();



    }
}
