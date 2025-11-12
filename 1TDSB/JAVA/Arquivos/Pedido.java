package aula17_ArrayList.exemplo4.controller;

import java.util.ArrayList;
import java.util.List;

import aula17_ArrayList.exemplo4.model.ItemPedido;

public class Pedido {
	
	//atributos
	private int numero;
	private List<ItemPedido> itens;
	
	//construtor
	public Pedido(int numero) {
		this.numero = numero;
		itens = new ArrayList<ItemPedido>();
	}
	
	public int getNumero() {
		return this.numero;
	}
	
	public void adicionarItem(ItemPedido item) {
		itens.add(item);
	}
	
	public boolean removerItem(ItemPedido item) {
		return itens.remove(item); //retorna um boolean
	}
	
	public List<ItemPedido> getItens(){
		return itens;
	}
	
	public double getValorTotal() {
		double valorTotal = 0;
		for (ItemPedido item : itens) {
			valorTotal += item.getSubtotal();
		}
		return valorTotal;
	}
}
