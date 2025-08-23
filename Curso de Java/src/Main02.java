public class Main02 {
    public static void main(String[] args) {

        //Variável mutável
        byte idade = 30;
        idade = 50;
        idade = 117;
        System.out.println(idade);

        //Variável imutável ou constante
        final String NOME = "Roberto"; //em nome de variável constante, se usa maiúsculas

        //NOME = "Ana"; //"Ana" não vai ser atribuído à variável NOME

        System.out.println(NOME);

    }
}
