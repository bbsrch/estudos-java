import java.util.Scanner;

public class Ex05 {
    public static void main(String[] args) {
        System.out.println("Digite um número:");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextByte();

        if(num % 2 == 0) {
            System.out.println("É um número par.");
        } else {
            System.out.println("É um número ímpar.");
        }
    }
}
