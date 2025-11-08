package mikael;
import java.util.Scanner;
public class MGB24 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB24 - Verificar se um número é positivo..."); 
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        double n; 

        System.out.print("\nDigite um número para verificar se é positivo: ");
        n = captura.nextDouble();
        
        while (n <= 0) { 
            System.out.println("o número não é positivo, digite outro: ");
            n = captura.nextDouble();
        }
        
        System.out.print("o número é positivo");
    }
}