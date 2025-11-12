package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.vo.Filme;

public class FilmeDAO {

    // Método para inserir um filme
    public void inserirFilme(Filme filme, Connection connection) throws SQLException {
        String sql = "INSERT INTO filmes (id, filme, ano, genero, ator, atriz) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, filme.getId());
            pstmt.setString(2, filme.getFilme());
            pstmt.setInt(3, filme.getAno());
            pstmt.setString(4, filme.getGenero());
            pstmt.setString(5, filme.getAtor());
            pstmt.setString(6, filme.getAtriz());
            pstmt.executeUpdate();
        }
    }

    // Método para atualizar um filme
    public void atualizarFilme(Filme filme, Connection connection) throws SQLException {
        String sql = "UPDATE filmes SET filme = ?, ano = ?, genero = ?, ator = ?, atriz = ? WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, filme.getFilme());
            pstmt.setInt(2, filme.getAno());
            pstmt.setString(3, filme.getGenero());
            pstmt.setString(4, filme.getAtor());
            pstmt.setString(5, filme.getAtriz());
            pstmt.setInt(6, filme.getId());
            pstmt.executeUpdate();
        }
    }

    // Método para deletar um filme
    public void deletarFilme(int id, Connection connection) throws SQLException {
        String sql = "DELETE FROM filmes WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    // Método para selecionar todos os filmes
    public ArrayList<Filme> selecionarTodosFilmes(Connection connection) throws SQLException {
        String sql = "SELECT * FROM filmes";
        ArrayList<Filme> listaFilmes = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                listaFilmes.add(new Filme(
                        rs.getInt("id"),
                        rs.getString("filme"),
                        rs.getInt("ano"),
                        rs.getString("genero"),
                        rs.getString("ator"),
                        rs.getString("atriz")
                ));
            }
        }
        return listaFilmes;
    }

    // Método para buscar um filme por ID
    public Filme buscarPorId(int id, Connection connection) throws SQLException {
        String sql = "SELECT * FROM filmes WHERE id = ?";
        Filme filme = null;

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    filme = new Filme(
                            rs.getInt("id"),
                            rs.getString("filme"),
                            rs.getInt("ano"),
                            rs.getString("genero"),
                            rs.getString("ator"),
                            rs.getString("atriz")
                    );
                }
            }
        }
        return filme; // Retorna null se o filme não for encontrado
    }
}