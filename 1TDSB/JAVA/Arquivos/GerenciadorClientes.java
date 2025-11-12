package TestCrud;

import java.sql.Connection;
import java.sql.SQLException;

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
	
}