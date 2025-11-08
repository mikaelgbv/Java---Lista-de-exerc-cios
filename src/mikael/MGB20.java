package mikael;
import java.util.Scanner;
public class MGB20 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB20 - Exercício 20: Números de Fibonacci (n termos)");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Quantos termos: ");
        int n = captura.nextInt();

        int a = 0;
        int b = 1;
        int c;

        System.out.print("Sequencia Fibonacci: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
        System.out.println(); 
    }
}