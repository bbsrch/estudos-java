package contas;

import clientes.Cliente;

// saldo, agência, número e titular
public class Conta {
	
	//atributos:
	private double saldo;
	private short agencia;
	private int numero;
	private Cliente titular;
	
	//métodos:
	public void deposita(double valor) {
		this.saldo += valor;
	}
	
	public boolean saca(double valor) {
		if(this.saldo >= valor) {
			this.saldo -= valor;
			return true;
		} else {
			System.out.println("Não há saldo suficiente. Saque negado.");
			return false;
		}
	}
	
	public boolean transfere(double valor, Conta destino) {
		if(this.saldo >= valor) {
			this.saldo -= valor;
			destino.deposita(valor);
			System.out.println("Pix feito com sucesso!");
			return true;
		} else {
			System.out.println("Pix negado por falta de saldo na conta.");
			return false;
		}
	}
	
	public double getSaldo() {
		return saldo;
	}
	
	public double getNumero() {
		return numero;
	}
	
	public void setNumero(int novoNumero) {
		this.numero = novoNumero;
	}
	
	public short getAgencia() {
		return agencia;
	}
	
	public void setAgencia(short novaAgencia) {
		this.agencia = novaAgencia;
	}
	
	public void setTitular(Cliente novoCliente) {
		this.titular = novoCliente;
	}
	
	public Cliente getTitular() {
		return titular;
	}

}
