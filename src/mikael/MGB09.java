package mikael;
import java.util.Scanner;
public class MGB09 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB09 - Exercício 9: Ordem crescente (três números)");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int n1 = captura.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = captura.nextInt();
        System.out.print("Digite o terceiro número: ");
        int n3 = captura.nextInt();

        int maior, menor, meio;

        if (n1 >= n2 && n1 >= n3) {
            maior = n1;
        } else if (n2 >= n1 && n2 >= n3) {
            maior = n2;
        } else {
            maior = n3;
        }
        
        if (n1 <= n2 && n1 <= n3) {
            menor = n1;
        } else if (n2 <= n1 && n2 <= n3) {
            menor = n2;
        } else {
            menor = n3;
        }
        
        meio = (n1 + n2 + n3) - maior - menor;

        System.out.println("Ordem crescente: " + menor + ", " + meio + ", " + maior);
    }
}