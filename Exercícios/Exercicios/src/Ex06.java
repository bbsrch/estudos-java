import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        System.out.println("Digite um número:");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextByte();

        for(int contador = 0; contador < 11; contador ++) {
            int mult = num * contador;
            System.out.println(num + " x " + contador + " = " + mult);
        }
    }
}
