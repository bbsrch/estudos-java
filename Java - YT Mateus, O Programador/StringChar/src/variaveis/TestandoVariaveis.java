package variaveis;

public class TestandoVariaveis {
	public static void main(String[] args) {
		System.out.println("Testando condicionais");
		int idade = 10;
		int qtdPessoa = 1;
		
		if (idade >= 18) {
			System.out.println("Você tem mais de 18 anos.");
			System.out.println("Você pode comprar álcool.");
		} else {
			if (qtdPessoa >= 2) {
				System.out.println("Ok, você é menor de idade, mas pode comprar pois está acompanhado.");
			} else {
				System.out.println("Você tem menos de 18 anos.");
				System.out.println("E não está acompanhado.");
			}
		}
	}
}
