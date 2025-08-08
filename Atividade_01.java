package tratamento_de_exceção;

import java.util.ArrayList;

public class Atividade_01 {

	public static void main(String[] args) {
		ArrayList<String> nomes = new ArrayList<>();
		
		try {
			nomes.add("Alice");
			nomes.add("Bob");
			nomes.add("Charlie");
		} catch (Exception erro) {
			System.out.println("Coloque apenas textos!!");
		}

		try {
			System.out.println("Nome: " + nomes.get(5));
		} catch (Exception erro) {
			System.out.println("A ArrayList não armazena esse valor!!");
		}

	}

}