package mikael;
import java.util.Scanner;
public class MGB35 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB35 - Exercício 35: Número positivo obrigatório");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int n;
        
        do {
            System.out.print("Digite um numero positivo: ");
            n = captura.nextInt();
            
            if (n <= 0) {
                System.out.println("Número inválido, tente novamente.");
            }
            
        } while (n <= 0); 
        
        System.out.println("Número positivo!");
        
    }
}