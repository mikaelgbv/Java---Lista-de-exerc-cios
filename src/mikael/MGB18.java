package mikael;
public class MGB18 {
    public static void main(String[] args) {
        System.out.println("*********************************************************");
        System.out.println("* Aluno: Mikael - RA: 0023570"); 
        System.out.println("* Classe MGB18 - Exercício 18: Múltiplos de 3 entre 1 e 30");
        System.out.println("*********************************************************");
        System.out.println("abaixo o restante do código ");
        System.out.println("---------------------------------");

        System.out.println("Multiplos de 3 (1 a 30):");
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) { 
                System.out.println(i);
            }
        }
    }
}