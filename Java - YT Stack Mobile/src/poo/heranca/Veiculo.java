package poo.heranca;

public class Veiculo {
    String cor;
    String placa;
    String ano;

    public Veiculo(String cor, String placa, String ano) {
        this.cor = cor;
        this.placa = placa;
        this.ano = ano;
    }

    public void detalhesVeiculo(String veiculo) {
        System.out.println(veiculo + " tem a cor " + cor + ", a placa " + placa + " e é do ano de " + ano);
    }
    public void acelerar(String veiculo) {
        System.out.println(veiculo + " está em movimento...");
    }
    public void frear(String veiculo) {
        System.out.println("A velocidade " + veiculo + " foi reduzida.");
    }
    public void abastecer(String veiculo, String combustivel) {
        System.out.println(veiculo + " está sendo abastecido com " + combustivel + ".");
    }
}
