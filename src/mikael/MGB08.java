package mikael;
import java.util.Scanner;
public class MGB08 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB08 - Exercício 8: Login simples");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        Scanner captura = new Scanner(System.in);
        
        String usuariocerto = "mikael";
        String senhacerta = "0023570";

        System.out.print("Digite o usuário: ");
        String usuario1 = captura.nextLine(); 
        System.out.print("Digite a senha: ");
        String senha1 = captura.nextLine();

        if (usuario1.equals(usuariocerto) && senha1.equals(senhacerta)) {
            System.out.println("Login efetuado com sucesso!");
        } else {
            System.out.println("Usuário ou senha inválidos.");
        }
    }
}