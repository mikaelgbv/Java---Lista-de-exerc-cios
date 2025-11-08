package mikael;
import java.util.Scanner;
public class MGB30 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB30 - Exercício 30: Menu até escolher sair");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        int op = 0; 

        while (op != 4) { 
            System.out.println("==== BEM VINDO ====");
            System.out.println("1 - JOGAR");
            System.out.println("2 - CONFIGURAÇÕES");
            System.out.println("3 - CRÉDITOS");
            System.out.println("4 - SAIR");
            System.out.print("Escolha uma opção: ");
            
            
            op = captura.nextInt();
            
            if (op == 1) {
                System.out.println("Procurando partida...");
            } else if (op == 2) {
                System.out.println("Abrindo as configurações...");
            } else if (op == 3) {
                System.out.println("Mikael Gomes Brandão Vilasboa - 23570.");
            } else if(op == 4){
                System.out.println("Fechando...");
            } else{
                System.out.println("Essa não é uma opção válida, por favor tente novamente.\n");
            }

        }
    }
}