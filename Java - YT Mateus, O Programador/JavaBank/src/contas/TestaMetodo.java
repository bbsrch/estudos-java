package contas;

public class TestaMetodo {
	
	public static void main(String[] args) {
		Conta contaGoverno = new Conta();
		
		contaGoverno.deposita(100);
		contaGoverno.deposita(70);
		System.out.println(contaGoverno.getSaldo());
		
		contaGoverno.saca(30); //retornou true e sacou
		System.out.println(contaGoverno.getSaldo());
		
		contaGoverno.saca(200); // retornou false e não alterou o saldo
		System.out.println("O saldo do Governo antes do pix é: " + contaGoverno.getSaldo());
		
		Conta contaMaria = new Conta();
		contaMaria.deposita(1000);
		System.out.println("O saldo da Maria antes do pix é: " + contaMaria.getSaldo());
		
		contaMaria.transfere(700, contaGoverno);
		System.out.println("O saldo da Maria DEPOIS do pix é: " + contaMaria.getSaldo());
		System.out.println("O saldo do Governo DEPOIS do pix é: " + contaGoverno.getSaldo());
		
	}
}
