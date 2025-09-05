import poo.Carro;
import poo.Moto;

public class Main12 {
    public static void main(String[] args) {
        Carro carro1 = new Carro("azul", "BSA9348", "2015");
        carro1.detalhesVeiculo("O Carro");
        carro1.abastecer("O Carro", "álcool");

        System.out.println("\n");

        Moto moto1 = new Moto("preta", "RIE4329", "2009");
        moto1.detalhesVeiculo("A moto");
        moto1.frear("da moto");

    }
}
