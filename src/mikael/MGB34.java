package mikael;
import java.util.Scanner;
public class MGB34 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB34 - Exercício 34: Pedir senha até acertar");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int senha;
        
        do {
            System.out.print("Digite a senha: ");
            senha = captura.nextInt();
            
            if (senha != 23570) {
                System.out.println("Senha Incorreta");
            }
            
        } while (senha != 23570);
        
        System.out.println("Senha correta! Bem vindo!");
    }
}