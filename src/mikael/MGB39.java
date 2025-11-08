package mikael;
import java.util.Scanner;
public class MGB39 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB39 - Exercício 39: Validar número entre 1 e 5");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int n;
        
        do {
            System.out.print("Digite valores de 1 a 5: ");
            n = captura.nextInt();
            
            if (n < 1 || n > 5) {
                System.out.println("Esse valor é inválido, tente novamente.");
            }
            
        } while (n < 1 || n > 5); 
    }
}