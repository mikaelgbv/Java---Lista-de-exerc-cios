package mikael;
public class MGB28 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB28 - Exercício 28: Soma dos pares entre 1 e 100");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");
        
        int i = 1;
        int soma = 0;
        
        while (i <= 100) {
            if (i % 2 == 0) { 
                soma = soma + i;
            }
            i++;
        }
        System.out.println("Soma dos pares (1 a 100): " + soma);
    }
}