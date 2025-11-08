package mikael;
import java.util.Scanner;
public class MGB05 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB05 - Notas e aprovação");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite a nota 1: ");
        double nota1 = captura.nextDouble();
        System.out.print("Digite a nota 2: ");
        double nota2 = captura.nextDouble();
        
        double media = (nota1 + nota2) / 2.0;
        
        System.out.println("Sua média é: " + media);

        if (media >= 7.0) {
            System.out.println("Você está aprovado! Parabéns");
        } else { 
            System.out.println("Você está reprovado...");
        }
    }
}