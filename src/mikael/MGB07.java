package mikael;
import java.util.Scanner;
public class MGB07 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB07 - Exercício 7: Triângulo válido e tipo");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite o lado A: ");
        double a = captura.nextDouble();
        System.out.print("Digite o lado B: ");
        double b = captura.nextDouble();
        System.out.print("Digite o lado C: ");
        double c = captura.nextDouble();

        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            if (a == b && b == c) {
                System.out.println("O triângulo é equilátero.");
            } else if (a == b || a == c || b == c) {
                System.out.println("O triângulo é isósceles.");
            } else {
                System.out.println("O triângulo é escaleno.");
            }
        } else {
            System.out.println("O triângulo não é válido.");
        }
    }
}