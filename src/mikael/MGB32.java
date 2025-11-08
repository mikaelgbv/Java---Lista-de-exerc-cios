package mikael;
import java.util.Scanner;
public class MGB32 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB32 - Exercício 32: Tabuada de um número");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int n = captura.nextInt();
        
        int i = 1;
        
        System.out.println("Tabuada do " + n + ":");
        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);
    }
}