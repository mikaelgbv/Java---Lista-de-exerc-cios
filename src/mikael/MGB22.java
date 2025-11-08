package mikael;
import java.util.Scanner;
public class MGB22 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB22 - Exercício 22: Soma de números até digitar zero");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int n;
        int soma = 0;

        System.out.print("Digite um numero (0 para): ");
        n = captura.nextInt(); 
        
        while (n != 0) { 
            soma = soma + n; 
            System.out.print("Digite um numero (0 para): ");
            n = captura.nextInt(); 
        }
        System.out.println("Soma: " + soma);
    }
}