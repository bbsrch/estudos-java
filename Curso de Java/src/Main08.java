import java.util.Arrays;

public class Main08 {
    public static void main(String[] args) {

        //Arrays
        //Array é uma variável que contêm muitos valores
        String[] listaCompras = {"Banana", "Uva", "Leite", "Farinha", "Arroz"};
        byte[] sorteio = {10, 20, 30, 40, 50, 60};
        float[] valor = {10.5f, 24.67f, 33.70f};

        System.out.println(listaCompras[0]);
        System.out.println(sorteio[4]);
        System.out.println(valor[2]);
        System.out.println(Arrays.toString(listaCompras));
    }
}
