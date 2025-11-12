package aula17_ArrayList.exemplo4.model;

public class Produto {
	
	//atributos
	private int id;
	private String nome;
	private double preco;
	
	//construtor
	public Produto(int id, String nome, double preco) {
		System.out.printf("*- Produto %s foi CRIADO! -*\n", nome);
		this.id = id;
		this.nome = nome;
		this.preco = preco;
	}

	
	//getters e setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	@Override
	public String toString() {
		return "Produto [id=" + id + ", nome=" + nome + ", preco=" + preco + "]";
	}
	
	
	
	
}
