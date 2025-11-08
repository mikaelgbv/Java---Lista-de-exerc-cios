package mikael;
import java.util.Scanner;
public class MGB27 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB27 - Exercício 27: Quantidade de números ímpares");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        
        int i = 1; 
        int n;
        int imp = 0; 
        
        System.out.println("Digite 10 numeros:");
        
        while (i <= 10) {
            n = captura.nextInt();
            if (n % 2 != 0) { 
                imp++;
            }
            i++; 
        }
        System.out.println("Total de impares: " + imp);
    }
}