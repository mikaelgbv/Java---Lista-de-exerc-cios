package mikael;
import java.util.Scanner;
public class MGB06 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB06 - Exercício 6: Múltiplo de 3 e/ou 5");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = captura.nextInt();

        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número é múltiplo de 3 e de 5.");
        } else if (numero % 3 == 0) {
            System.out.println("O número é múltiplo de 3.");
        } else if (numero % 5 == 0) {
            System.out.println("O número é múltiplo de 5.");
        } else {
            System.out.println("O número não é múltiplo nem de 3 nem de 5.");
        }
    }
}