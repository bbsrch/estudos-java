import java.util.Scanner;

public class Main04 {
    public static void main(String[] args) {

        //Entrada de dados
        String nome;
        byte idade;
        String curso;

        Scanner entradaUser = new Scanner(System.in);

        System.out.println("Qual é o seu nome? ");
        nome = entradaUser.nextLine();

        System.out.println("Qual a sua idade?");
        idade = entradaUser.nextByte();
        entradaUser.nextLine(); //usa isso para pular para a próxima linha

        System.out.println("O que você estuda?");
        curso = entradaUser.nextLine();

        System.out.println("Meu nome é " + nome + ", tenho " + idade + " anos. Faço faculdade de " + curso);
    }
}
