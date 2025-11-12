package aula15_1_arrayObjetos.gerenciador;

import java.util.ArrayList;

import aula15_1_arrayObjetos.model.Contato;

/**
 * 
 * @author Fernando
 *
 *ArrayList
 * - Array dinaminco
 * - Pode ser alterado em tempo de execução
 * - Framework Collection
 * - Pacote java.util (importar)
 * 
 */

public class GerenciadorContatosArrayList {

	//atributos
	private ArrayList<Contato> contatos; //declarando um arrayList
	
	//construtor
	public GerenciadorContatosArrayList() {
		System.out.println("*** LISTA CRIADA! ***");
		
		//instanciando o ArrayList (contatos)
		contatos = new ArrayList<Contato>();
	}
	
	//métodos operacionais - manipulação da lista
	public void adicionar(Contato contato) {
		contatos.add(contato);
		System.out.println(contato.getNome() + " adicionado na LISTA!");
	}
	
	//removendo pelo objeto
	public Contato remover(Contato contato) {
		contatos.remove(contato);
		return contato; //retornando o objeto
	}
	
	//removendo pelo índice
	public String remover(int indice) {
		//Contato contato = contatos.get(indice); 
		Contato contato = contatos.remove(indice);
		return contato.getNome(); //retornando apenas o nome (String)
	}
	
	
	//listando os contatos
	public void listar() {
		//foreach
		System.out.println("*** FOREACH ***");
		System.out.println("===============");
		
		for (Contato contato : contatos) {
			System.out.println(contato.toString());
		}
		
		
		//for "tradicional"
		System.out.println("for tradicional");
		for(int i = 0; i < contatos.size(); i++) {
			System.out.println(contatos.get(i).toString());
		}
	}

	
	/**
	 * TO DO
	 * - Criar um método para criar um Contato
	 * - Criar um método para atualizar um Contato
	 */		
}
