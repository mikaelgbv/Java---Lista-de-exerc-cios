package mikael;
import java.util.Scanner;
public class MGB33 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB33 - Exercício 33: Menu com opção de sair");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int op;
        
        do {
            System.out.println("MENU");
            System.out.println("1- ENTRAR");
            System.out.println("2- SAIR");
            System.out.print("Escolha uma das opções: ");
            
            op = captura.nextInt();
            
            if (op == 1) {
                System.out.println("Entrando...");
                
            }else if (op == 2){
            	System.out.println("Saindo...");
            	
            }else {
            	System.out.println("Essa opção não é válida, tente novamente.");
            }
            
        } while (op != 2); 
    }
}