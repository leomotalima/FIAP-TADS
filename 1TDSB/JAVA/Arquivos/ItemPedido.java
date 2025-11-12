package aula17_ArrayList.exemplo4.model;

public class ItemPedido {
	
	//atributos
	private Produto produto;
	private int quantidade;
	
	//construtor
	public ItemPedido(Produto produto, int quantidade) {
		System.out.printf("ItemPedido criado: %s \n", produto.getNome());
		this.produto = produto;
		this.quantidade = quantidade;
	}

	//método operacional
	public double getSubtotal() {
		return produto.getPreco() * quantidade;
	}
	
	//getters and setters
	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
}
