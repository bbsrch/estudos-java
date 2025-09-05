package clientes;

import contas.Conta;

public class TestaBanco {
	
	public static void main(String[] args) {
		Cliente andre = new Cliente();
		andre.setNome("Amdré");
		andre.setCpf("123.345.567-89");
		andre.setProfissao("Programador");
		
		Conta contaAndre = new Conta();
		contaAndre.deposita(1000);
		
		
	}
}
