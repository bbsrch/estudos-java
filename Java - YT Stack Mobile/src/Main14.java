import poo.Conta;

public class Main14 {
    public static void main(String[] args) {
        Conta contaRafa = new Conta();
        contaRafa.setNumero(837469);
        contaRafa.setSaldo(2343.98);
        contaRafa.transferir(200);
        contaRafa.sacar(1000);

        System.out.println("O número da minha conta é " + contaRafa.getNumero());
        System.out.println("Meu saldo atual: " + contaRafa.getSaldo());
    }
}
