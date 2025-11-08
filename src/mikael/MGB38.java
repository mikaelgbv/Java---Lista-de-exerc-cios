package mikael;
import java.util.Scanner;
public class MGB38 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB38 - Exercício 38: Confirmar saída com 's'");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        char op;
        
        do {
            System.out.print("Deseja sair? (s/n): ");
            op = captura.next().charAt(0);
            
        } while (op != 's' && op != 'S');
    }
}