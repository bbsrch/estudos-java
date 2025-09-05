package contas;

public class TestaReferencia {
	public static void main(String[] args) {
		Conta primeiraConta = new Conta();
		primeiraConta.deposita(300);
		System.out.println("O saldo da primeira conta é: " + primeiraConta.getSaldo());
		
		Conta segundaConta = new Conta();
		System.out.println("O saldo da segunda conta é: " + segundaConta.getSaldo());
		
		segundaConta.deposita(100);
		System.out.println("O saldo da segunda conta agora é: " + segundaConta.getSaldo());
		System.out.println("O saldo da primeira conta agora é: " + primeiraConta.getSaldo());

		if (primeiraConta == segundaConta) {
			System.out.println("Elas são iguais.");
		} else {
			System.out.println("Elas são diferentes.");
		}
		
		System.out.println(primeiraConta);
		System.out.println(segundaConta);
	}
}
