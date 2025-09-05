import java.util.Scanner;

public class Main10 {
    public static void main(String[] args) {

        //Switch

        System.out.println("Escolha um opção:\n1- Ver fatura do cartão\n2- Saldo da conta\n3- Poupança\n4- Câmbio");

        Scanner entradaUser = new Scanner(System.in);
        byte opcoesBanco = entradaUser.nextByte();

        switch (opcoesBanco) {
            case 1:
                System.out.println("O valor da fatura é R$999,79");
                break;

            case 2:
                System.out.println("O saldo da conta é R$00,00");
                break;

            case 3:
                System.out.println("Sua poupança rende: menos que a inflação");
                break;

            case 4:
                System.out.println("O dólar está R$5,49");
                break;

            default:
                System.out.println("Nenhuma opção válida digitada");
        }

    }
}
