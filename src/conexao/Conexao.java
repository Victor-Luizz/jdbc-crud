package conexao;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	private String url;
	private String senha;
	private String usuario;
	
	public Conexao(String url,String senha,String usuario) {
		this.url=url;
		this.senha=senha;
		this.usuario=usuario;
	}

	public Connection conectar() throws SQLException {
		Connection conn = DriverManager.getConnection(url, usuario, senha);
		return conn;

	}
}
