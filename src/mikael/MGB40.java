package mikael;
import java.util.Scanner;
public class MGB40 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB40 - Exercício 40: Mostrar maior (até digitar negativo)");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int n;
        int maior = 0; 
        
        do {
            System.out.print("Digite um numero: ");
            n = captura.nextInt();
            
            if (n > maior) {
                maior = n;
            }
            
        } while (n >= 0); 
        
        System.out.println("o número maior é: " + maior);
    }
}