package ddd;

import java.util.Scanner;

public class Exemplo2Vetor {
	
	private Scanner input;
	
	//exemplos de métodos operacionais
	public int tamanhoVetor() {
		System.out.println("*-* Tamanho do Vetor *-*");
		input = new Scanner(System.in);
		System.out.println("Tamanho: ");
		int t = input.nextInt();
		return t;
	}
	
	public int[] criarVetor(int tamanho) {
		System.out.println("*-* CRIA VETOR *-*");
		//instanciando o vetor
		int[] vetor = new int[tamanho];
		return vetor; //retorna o vetor
	}
	
	public int[] popularVetor(int[] vetor) {
		System.out.println("*-* POPULAR VETOR *-*");
		input = new Scanner(System.in);
		for(int i=0; i<vetor.length; i++) {
			System.out.printf("vetor[%d]: ", i);
			vetor[i] = input.nextInt();
		}
		return vetor;
	}
	
	public void imprimir(int[] vetor) {
		System.out.println("*-* IMPRIME VETOR *-*");
		for(int i=0; i<vetor.length; i++) {
			System.out.printf("vetor[%d]: %d \n", i, vetor[i]);
		}
	}	
}
