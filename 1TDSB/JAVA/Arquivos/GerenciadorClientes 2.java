package TestCrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.util.ArrayList;
import java.util.List;

import oracle.jdbc.pool.OracleDataSource;

/**
 * 
 * @author Fernando
 * - Driver JDBC - Java Database Connectivity
 * - Executar instruções SQL (Qualquer banco de dados relacional)
 * - Pacote java.sql (biblioteca Java)
 * - Classe DriverManager
 * - Interfaces (Driver, Connection, Statement, PreparedStatement, ResultSet
 *
 */

public class GerenciadorClientes{
	
	//jdbc:oracle:thin:@//[HOST][:PORT]/SERVICE
	private String url = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl";
	private Connection conn;
	
	public GerenciadorClientes() throws SQLException {
		
		OracleDataSource ods = new OracleDataSource();
		
		//configurando a URL
		ods.setURL(url);
		
		//configurando o usuário
		ods.setUser(Credenciais.user);
		
		//configundo a senha
		ods.setPassword(Credenciais.pwd);
		
		//obtendo uma conexão com o jdbc
		conn = ods.getConnection();

	}
	
	//método inserir(Cliente cliente)
	//método deletar(int id)
	
	public void atualizar(Cliente cliente) {
		String sql = "UPDATE <tabela> SET <nome> = ?,"
				+ " <sobrenome> = ? WHERE <id> = ?";
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setString(1, cliente.getNome());
			ps.setString(2, cliente.getSobrenome());
			ps.setInt(3, cliente.getId());
			ps.execute();
			
		} catch (SQLException e) {
			if(conn == null) {
				System.err.println("Conexão nula!");
			}else if(conn != null) {
				System.err.println("Erro na transação UPTDATE! " + e.getStackTrace());
			}
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {				
				e.printStackTrace();
			}
		}
	}
	
	public List<Cliente> listar(){
		List<Cliente> clientes = new ArrayList<Cliente>();
		
		String sql = "SELECT * FROM <tabela>"; //<tabela> é o nome da tabela que está no ORACLE
		
		try {
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				int id = rs.getInt(0);
				String nome = rs.getString(1);
				String sobrenome = rs.getString("sobrenome");
				
				clientes.add(new Cliente(id, nome, sobrenome));
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {				
				e.printStackTrace();
			}
		}
		
		return clientes;
	}	
}