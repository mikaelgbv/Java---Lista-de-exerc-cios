package mikael;
public class MGB13 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB13 - Exercício 13: Soma dos 100 primeiros números");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");

        int soma = 0; 
        
        for (int i = 1; i <= 100; i++) {
            soma = soma + i; 
        }

        System.out.println("Soma de 1 a 100: " + soma);
    }
}