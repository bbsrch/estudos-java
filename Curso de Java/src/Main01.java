public class Main01 {
    public static void main(String[] args) {

        //TIPO + NOME + VALOR ATRIBUÍDO;
        //Primitivos (começam em letra minúscula, exceto String)
        String nome = "André"; //aspas duplas
        char sexo = 'M'; //aspas simples
        byte idade = 127;
        short estoque = 32767;
        int telefone = 2147483647;
        long cdgBarras = 9223372036854775807L;
        float fl = 12.1234567f; //até 7 casas decimais
        double db = 12.111112222233333; //até 15 casas decimais
        boolean botaoAtivado = true;
        var sobrenome = " Barbosa da Rocha"; //variável que reconhece automaticamente o valor atribuído

        System.out.print(nome);
        System.out.println(sobrenome);
        System.out.println(sexo);
        System.out.println(telefone);
        System.out.println(db);
        System.out.println(botaoAtivado);

        //Classes Wrappers (variáveis com mais recursos)
        Byte idadew = 120;
        Short estoquew = 32767;
        Integer telefonew = 2147483647;
        Float flw = 12.1234567f;

        System.out.println(flw.intValue()); //função que só pega a parte inteira do número
    }
}