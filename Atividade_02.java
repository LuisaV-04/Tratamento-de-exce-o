package tratamento_de_exceção;

import java.util.Scanner;

public class Atividade_02 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double x = 0;

		try {
			System.out.println("Informe a nota: ");
			x = ler.nextDouble();
		} catch (Exception erro) {
			System.out.println("Informe apenas valores numéricos!");
			System.exit(0);
		}

		if (x >= 6) {
			System.out.println("Você está aprovado!");
		} else if (x < 6 && x >= 4) {
			System.out.println("Exame");
		} else {
			System.out.println("Reprovado");
		}

		ler.close();
	}

}