public class Main09 {
    public static void main(String[] args) {

        //Estruturas de repetição
        byte contador = 0;
        String[] listaCompras = {"Banana", "Uva", "Leite", "Farinha", "Arroz"};

        while (contador <= 3) {
            System.out.println(contador);
            contador ++;
        }

        for (int indice = 0; listaCompras.length <= 5; indice++) {
            System.out.println(listaCompras[indice]);
        }

    }
}
