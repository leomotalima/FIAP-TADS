package ddd;

public class Exemplo2VetorTeste {
	public static void main(String[] args) {
		Exemplo2Vetor exemplo2 = new Exemplo2Vetor();
		int t = exemplo2.tamanhoVetor();
		int[] v = exemplo2.criarVetor(t);
		v = exemplo2.popularVetor(v);
		exemplo2.imprimir(v);
	}
}
