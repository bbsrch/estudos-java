package variaveis;

public class TestandoCondicionais {
	public static void main(String[] args) {
		System.out.println("Testando condicionais");
		int idade = 20;
		int qtdPessoa = 2;
		boolean acompanhado = qtdPessoa >= 2;
		
		System.out.println("Valor de acompanhado é " + acompanhado);
		
		if (idade >= 18 && acompanhado) {
			System.out.println("Você pode comprar uma bebida.");
		} else {
			System.out.println("Você não pode comprar bebidas.");
		}
	}
}
