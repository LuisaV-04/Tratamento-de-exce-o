package tratamento_de_exceção;

import java.util.Scanner;

public class Atividade_03 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		double valor1 = 0, valor2 = 0, valor3 = 0;

		try {
			System.out.println("Informe o valor 1: ");
			valor1 = ler.nextDouble();
			System.out.println("Informe o valor 2: ");
			valor2 = ler.nextDouble();
			System.out.println("Informe o valor 3: ");
			valor3 = ler.nextDouble();
		} catch (Exception erro) {
			System.out.println("Informe apenas valores numéricos!!!");
			System.exit(0);
		}

		if (valor1 == valor2 && valor1 == valor3) {
			System.out.println("Todos iguais!");
		} else if (valor1 > valor2 && valor1 > valor3) {
			System.out.println("O 1º valor é o maior: " + valor1);
		} else if (valor2 > valor3) {
			System.out.println("O 2º valor é o maior: " + valor2);
		} else {
			System.out.println("O 3º valor é o maior: " + valor3);
		}

		ler.close();

	}

}