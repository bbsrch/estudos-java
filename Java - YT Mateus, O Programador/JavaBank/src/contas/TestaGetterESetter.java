package contas;

import clientes.Cliente;

public class TestaGetterESetter {

	public static void main(String[] args) {
		Conta conta = new Conta();
		conta.setNumero(928930);
		System.out.println(conta.getNumero());
		
		Cliente cliente = new Cliente();
		cliente.setCpf("123.342.543-76");
		cliente.setNome("André");
		conta.setTitular(cliente);
		
		System.out.println(conta.getTitular().getCpf());
		System.out.println(conta.getTitular().getNome());
	}
}
