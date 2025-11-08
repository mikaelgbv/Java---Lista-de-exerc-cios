package mikael;
public class MGB14 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB14 - Exercício 14: Números pares de 0 a 50");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");

        System.out.println("Numeros pares de 0 a 50:");
        for (int i = 0; i <= 50; i++) {
            if (i % 2 == 0) { 
                System.out.println(i);
            }
        }
    }
}