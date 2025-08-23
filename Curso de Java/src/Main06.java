import java.util.Scanner;

public class Main06 {
    public static void main(String[] args) {

        /*Operadores relacionais
        == Igual a
        != Diferente de
        > Maior que
        < Menor que
        >= Maior ou igual a
        <= Menor ou igual a
*/
        //Estruturas de decisão
        Scanner entrada = new Scanner(System.in);
        System.out.println("Qual a sua idade?");
        byte a = entrada.nextByte();

        if (a < 12) {
            System.out.println("Criança!");
        } else if (a <= 17) {
            System.out.println("Adolescente!");
        } else {
            System.out.println("Adulto!");
        }

    }
}
