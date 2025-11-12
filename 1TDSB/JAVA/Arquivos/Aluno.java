package aula15_1_arrayObjetos;

public class Aluno{
	
	//atributos
	private int matricula;
	private String nome;
	private String turma;
	private float media;
	
	//construtor vazio
	public Aluno() {
		System.out.println("Contrutor vazio - objeto Aluno criado!");
	}

	
	//construtor cheio - parametrizado
	public Aluno(int matricula, String nome, String turma) {
		System.out.println("Contrutor cheio - objeto Aluno criado!");
		this.matricula = matricula;
		this.nome = nome;
		this.turma = turma;
		this.media = 0;
	}

	//getters and setters
	public int getMatricula() {
		return matricula;
	}


	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getTurma() {
		return turma;
	}


	public void setTurma(String turma) {
		this.turma = turma;
	}


	public float getMedia() {
		return media;
	}


	public void setMedia(float media) {
		this.media = media;
	}


	// método toString (mostrar os dados do objeto Aluno)
	@Override
	public String toString() {
		return "Aluno [matricula=" + matricula + ", nome=" + nome + ", turma=" + turma + ", media=" + media + "]";
	}
}