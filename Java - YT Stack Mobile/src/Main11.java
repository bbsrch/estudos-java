import poo.Carro;

public class Main11 {
    public static void main(String[] args) {

        /*
        public -> todas as classes terão acesso
        private -> só a própria classe tem acesso
        protected -> visível somente em subclasses
         */

        Carro carro = new Carro("vermelha", "SDHA342", "2012");
        carro.marcha1();
        //carro.marcha2(); //não consigo acessar porque é privado
    }
}
