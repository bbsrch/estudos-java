public class Main07 {
    public static void main(String[] args) {

        /*Operadores lógicos
        || or
        && and
*/
        byte a = 10;
        byte b = 20;
        byte c = 30;
        byte d = 40;


        if (a == b && c == d) {
            System.out.println("a é igual b E c é igual d");
        } else if (a > c || b > a) {
            System.out.println("a é maior que c OU b é maior que a");
        } else {
            System.out.println("Tudo errado!");
        }
    }
}
