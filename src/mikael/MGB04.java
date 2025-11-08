package mikael;
import java.util.Scanner;
public class MGB04 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB04 - Pode votar?");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite a sua idade: ");
        int idade = captura.nextInt();

        if (idade < 16) {
            System.out.println("Você não pode votar.");
        } else { 
            System.out.println("Você pode votar.");
        }
    }
}