package poo;

public class Conta {
    private int numero;
    private double saldo;

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void transferir(double saldo) {
        this.saldo -= saldo;
        System.out.println("Foi transferido R$" + saldo);
    }

    public void sacar(double saldo) {
        this.saldo -= saldo;
        System.out.println("Foi sacado R$" + saldo);
    }
}
