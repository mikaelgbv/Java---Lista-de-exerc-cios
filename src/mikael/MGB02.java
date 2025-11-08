package mikael;
import java.util.Scanner;
public class MGB02 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB02 - Par ou ímpar");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");

        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = captura.nextInt();

        if (numero % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número ímpar.");
        }
    }
}