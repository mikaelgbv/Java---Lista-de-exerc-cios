package mikael;
import java.util.Scanner;
public class MGB25 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB25 - Exercício 25: Tabuada com while");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int n = captura.nextInt();
        
        int i = 1; 
        
        System.out.println("Tabuada do " + n + ":");
        while (i <= 10) {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++; 
        }
    }
}