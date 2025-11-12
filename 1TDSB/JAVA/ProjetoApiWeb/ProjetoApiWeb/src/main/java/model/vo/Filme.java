package model.vo;

public class Filme {

    private int id;
    private String filme;
    private int ano;
    private String genero;
    private String ator;
    private String atriz;

    // Construtor padrão
    public Filme() {
        
    }

    // Construtor com parâmetros
    public Filme(int id, String filme, int ano, String genero, String ator, String atriz) {
        this.id = id;
        this.filme = filme;
        this.ano = ano;
        this.genero = genero;
        this.ator = ator;
        this.atriz = atriz;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFilme() {
        return filme;
    }

    public void setFilme(String filme) {
        this.filme = filme;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getAtor() {
        return ator;
    }

    public void setAtor(String ator) {
        this.ator = ator;
    }

    public String getAtriz() {
        return atriz;
    }

    public void setAtriz(String atriz) {
        this.atriz = atriz;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", filme='" + filme + '\'' +
                ", ano=" + ano +
                ", genero='" + genero + '\'' +
                ", ator='" + ator + '\'' +
                ", atriz='" + atriz + '\'' +
                '}';
    }
}