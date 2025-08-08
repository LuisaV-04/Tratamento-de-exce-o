package tratamento_de_exceção;

import java.util.Scanner;

public class Atividade_04 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		int numero = 0;

		try {
			System.out.println("Escolha um número entre 1 e 3: ");
			numero = ler.nextInt();
		} catch (Exception erro) {
			System.out.println("Informe apenas números inteiros");
			System.exit(0);
		}

		switch (numero) {
		case 1:
			System.out.println("O número escolhido foi 1.");
			break;
		case 2:
			System.out.println("O número escolhido foi 2.");
			break;
		case 3:
			System.out.println("O número escolhido foi 3.");
			break;
		default:
			System.out.println("O número escolhido é inválido! Digite um número entre 1 e 3.");
			break;
		}
		ler.close();
	}

}