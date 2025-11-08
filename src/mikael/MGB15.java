package mikael;
import java.util.Scanner;
public class MGB15 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB15 - Exercício 15: Fatorial de um número");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int n = captura.nextInt();
        
        int fat = 1; 

        for (int i = 1; i <= n; i++) {
            fat = fat * i;
        }
        System.out.println("Fatorial: " + fat);
    }
}