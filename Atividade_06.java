package tratamento_de_exceção;

import java.util.Scanner;

public class Atividade_06 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);

		int a[] = new int[2];
		int b[] = new int[2];
		int c[] = new int[4];

		try {
			for (int i = 0; i < 2; i++) {
				System.out.println("Informe o " + (i + 1) + "º valor: ");
				a[i] = ler.nextInt();
			}
			for (int i = 0; i < 2; i++) {
				System.out.println("Informe o " + (i + 3) + "º valor: ");
				b[i] = ler.nextInt();
			}
		} catch (Exception erro) {
			System.out.println("Informe apenas números inteiros!!!");
			System.exit(0);
		}
		for (int i = 0; i < 2; i++) {
			c[i] = a[i];
			c[i + 2] = b[i];
		}
		for (int i = 0; i < 4; i++) {
			System.out.println((i + 1) + "º valor: " + c[i]);
		}
		ler.close();

	}

}