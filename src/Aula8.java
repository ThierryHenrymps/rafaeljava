import java.util.Scanner;
public class Aula8 {
    public static void main(String[]agrs){
        //aula para array em java
        Scanner input = new Scanner(System.in);

        int numAlunos = 5;
        double[] notaAlunos = new double[numAlunos];

        for(int i = 0;i< numAlunos; ++i){
          System.out.println("Insira a nota do "+ (i+1)+ " aluno");
           notaAlunos[i] = input.nextDouble();
        }
        
         for(int i = 0;i< numAlunos; ++i){
          System.out.println("a nota do "+ (i+1)+" aluno: "+notaAlunos[i]+" valor");
         }
    }

}
