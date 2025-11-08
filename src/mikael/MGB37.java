package mikael;
import java.util.Scanner;
public class MGB37 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB37 - Exercício 37: Soma até múltiplo de 10");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int n;
        int soma = 0;
        
        do {
            System.out.print("Digite um numero: ");
            n = captura.nextInt();
            soma = soma + n;
            
        } while (n % 10 != 0); 
        
        System.out.println("a soma dos números é: " + soma);
    }
}