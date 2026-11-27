package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexao.Conexao;
import entities.Produtos;

public class Produtodao {
	private Conexao conexao;

	public void inserir(Produtos produto) throws SQLException {
		Connection conn= conexao.conectar();
		String sql="INSERT INTO produtos (nome, preco, quantidade) VALUES(?, ?, ?)";
		PreparedStatement stmt= conn.prepareStatement(sql);
		stmt.setString(1, produto.getnome());
		stmt.setDouble(2, produto.getPreco());
		stmt.setInt(3, produto.getQuantidade());
		stmt.executeUpdate();
		stmt.close();
		conn.close();
	}
	
	public List<Produtos>listar()throws SQLException {
		Connection conn = conexao.conectar();
		String sql="SELECT * FROM produtos";
		PreparedStatement stmt = conn.prepareStatement(sql);
		ResultSet rs= stmt.executeQuery();
		List<Produtos>lista= new ArrayList<>();
		while(rs.next()) {
			Produtos produto = new Produtos(rs.getLong("id"), rs.getString("nome"), rs.getDouble("preco"), rs.getInt("quantidade"));
			lista.add(produto);
		}
		rs.close();
		stmt.close();
		conn.close();
		
		return lista;
	}
	public void atualizar(Produtos produto)throws SQLException  {
		Connection conn = conexao.conectar();
		String sql="UPDATE produtos SET nome = ?, preco = ?, quantidade = ? WHERE id = ?";
		PreparedStatement stmt =conn.prepareStatement(sql);
		stmt.setString(1, produto.getnome());
		stmt.setDouble(2, produto.getPreco());
		stmt.setInt(3, produto.getQuantidade());
		stmt.setLong(4, produto.getId());
		stmt.executeUpdate();
		stmt.close();
		conn.close();
		
	}
	public void exclusao(Long id)throws SQLException{
		Connection conn= conexao.conectar();
		String sql="DELETE FROM produtos WHERE id = ?";
		PreparedStatement stmt= conn.prepareStatement(sql);
		stmt.setLong(1, id);
		stmt.executeUpdate();
		stmt.close();
		conn.close();
	}
	
	public Produtodao(Conexao conexao) {
		this.conexao=conexao;
		
	}
	
}
