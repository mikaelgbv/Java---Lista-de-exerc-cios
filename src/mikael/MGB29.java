package mikael;
import java.util.Scanner;
public class MGB29 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB29 - Exercício 29: Contar dígitos de um número");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int n = captura.nextInt();
        
        int cont = 0;
        
        if (n == 0) {
            cont = 1;
        } else {
            int aux = n; 
            while (aux > 0) {
                aux = aux / 10;
                cont++;
            }
        }
        System.out.println("Seu número tem: " + cont + " digito(s).");
    }
}