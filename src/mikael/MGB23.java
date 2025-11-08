package mikael;
import java.util.Scanner;
public class MGB23 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB23 - Exercício 23: Senha correta");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        String senha;

        System.out.print("\nDigite sua senha de 5 digitos ou menos: ");
        senha = captura.nextLine();

        while (!senha.equals("23570")) {
            System.out.println("a senha está incorreta, tente novamente.");
            System.out.print("\nDigite sua senha de 5 digitos ou menos: ");
            senha = captura.nextLine();
        }
        
        System.out.println("a senha está correta! bem vindo!"); 
    }
}