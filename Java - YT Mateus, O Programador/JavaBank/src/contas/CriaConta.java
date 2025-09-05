package contas;

public class CriaConta {

	public static void main(String[] args) {
		Conta primeiraConta = new Conta();
		primeiraConta.deposita(200);
		System.out.println("O saldo da primeira conta é " + primeiraConta.getSaldo() + " reais.");
		
		primeiraConta.deposita(100);

		Conta segundaConta = new Conta();
		segundaConta.deposita(50);
		
		System.out.println("Primeira conta: " + primeiraConta.getSaldo());
		System.out.println("Segunda conta: " + segundaConta.getSaldo());
		
		System.out.println(segundaConta.getNumero());
	}
}
