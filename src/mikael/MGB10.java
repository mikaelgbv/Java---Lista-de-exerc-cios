package mikael;
import java.util.Scanner;
public class MGB10 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB10 - Exercício 10: Ano bissexto");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite o ano: ");
        int ano = captura.nextInt();

        if ( (ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0) ) {
            System.out.println("É BISSEXTO");
        } else {
            System.out.println("NÃO É BISSEXTO");
        }
    }
}