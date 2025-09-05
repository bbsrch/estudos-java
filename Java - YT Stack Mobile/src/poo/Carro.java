package poo;

import poo.heranca.Veiculo;

public class Carro extends Veiculo {

    public Carro(String cor, String placa, String ano) {
        super(cor, placa, ano);
    }

    public void marcha1() {
        System.out.println("Passando a primeira marcha.");
    }

    private void marcha2() {
        System.out.println("Passando a segunda marcha.");
    }
}
