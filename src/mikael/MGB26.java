package mikael;
import java.util.Scanner;
public class MGB26 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB26 - Exercício 26: Número primo com while");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int n = captura.nextInt();
        
        int div = 0;
        int i = 1; 
        
        while (i <= n) {
            if (n % i == 0) {
                div++; 
            }
            i++; 
        }
        
        if (div == 2) {
            System.out.println("É PRIMO");
        } else {
            System.out.println("NÃO É PRIMO");
        }
    }
}