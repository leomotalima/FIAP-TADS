package model.bo;

import model.vo.Filme;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class FilmeBO {

    private List<Filme> filmes;

    public FilmeBO() {
        this.filmes = new ArrayList<>();
    }

    public void inserirFilme(Filme filme) {
        if (filme == null) {
            throw new IllegalArgumentException("Filme não pode ser nulo");
        }
        if (filmes.contains(filme)) {
            throw new IllegalArgumentException("Filme já existe na lista");
        }
        filmes.add(filme);
    }
    
    public boolean atualizarFilme(Filme filme) {
		// TODO Auto-generated method stub
		return false;
	}

    public void deletarFilme(final int id) {
        filmes.removeIf(new Predicate<Filme>() {
			@Override
			public boolean test(Filme filme) {
				return filme.getId() == id;
			}
		});
    }

    public List<Filme> listarFilmes() {
        return new ArrayList<>(filmes);
    }

    public Filme buscarFilmePorId(int id) {
        for (Filme filme : filmes) {
            if (filme.getId() == id) {
                return filme;
            }
        }
        return null; // ou lançar uma exceção se preferir
    }

	
}
