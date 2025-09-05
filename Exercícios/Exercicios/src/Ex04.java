import javax.rmi.ssl.SslRMIClientSocketFactory;
import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args) {
        System.out.println("Digite sua idade:");
        Scanner scanner = new Scanner(System.in);
        byte idade = scanner.nextByte();

        if(idade >= 18) {
            System.out.println("Você é maior de idade.");
        } else {
            System.out.println("Você é menor de idade.");
        }
    }
}
