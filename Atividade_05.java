package tratamento_de_exceção;

import java.util.Scanner;

public class Atividade_05 {

	public static void main(String[] args) {
	
		Scanner ler = new Scanner(System.in);
		int fat = 1, num = 0;

		try {
			System.out.println("Informe o fatorial: ");
			num = ler.nextInt();
		} catch (Exception erro) {
			System.out.println("Informe apenas números inteiros!!!");
			System.exit(0);
		}

		if (num < 0) {
			System.out.println("Não existe fatorial de número negativo!!!");
			System.exit(0);
		}
		for (int i = 1; i <= num; i++) {
			fat *= i;
		}
		System.out.println("O fatorial de " + num + " é: " + fat);
		ler.close();

	}

}