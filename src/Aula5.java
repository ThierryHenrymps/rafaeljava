import java.util.Scanner;

public class Aula5 {
    public static void main(String[]agrs){
        Scanner input = new Scanner(System.in);
        double base,altura,areaRetangulo;

        System.out.println("informe o valor da base: ");
        base = input.nextDouble();

        System.out.println("informe o valor da altura");
        altura = input.nextDouble();

        areaRetangulo = base * altura;

        System.out.println("Area de um retangulo de base = " + base);
        System.out.println("e altura" + altura);
        System.out.println("e" + areaRetangulo);
input.close();

    }

}
