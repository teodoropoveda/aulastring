package Aula1;

import java.util.Scanner;

public class Snippet {
	
	public static void main(String[] args) {
		
		String frase ;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe uma frase: ");
		frase = ler.next();
		ler.close();
		
		int tamanho = frase.length();
		
		System.out.println("O tamannho da frase é: " + tamanho);
		
	}
	
}
