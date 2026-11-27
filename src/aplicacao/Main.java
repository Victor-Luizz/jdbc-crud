package aplicacao;

import java.sql.SQLException;

import conexao.Conexao;
import dao.Produtodao;
import entities.Produtos;

public class Main {

	public static void main(String[] args)  {
		
		System.out.println(System.getenv("DB_PASSWORD") != null ? "Senha encontrada" : "Senha não encontrada!");
		
		Conexao conexao= new Conexao("jdbc:mysql://localhost:3306/loja",System.getenv("DB_PASSWORD"),"root");
		Produtodao dao = new Produtodao(conexao);
		Produtos produto = new Produtos(null, "Notebook", 3.500, 5);
		Produtos produto2 = new Produtos(null, "Celular", 2.800, 10);
		try {
			Produtos produtoatualizado = new Produtos(1L, "TV", 4.500, 40);
			dao.atualizar(produtoatualizado);
			dao.inserir(produto);
			dao.inserir(produto2);
			dao.exclusao(5L);
			System.out.println("Produto cadastrado");
			System.out.println("Produto atualizado");
			System.out.println("Produto excluído");
			
			for(Produtos p : dao.listar()) {
				System.out.println("ID: "+p.getId());
				System.out.println("Nome : "+p.getnome());
				System.out.println("Preço : "+p.getPreco());
				System.out.println("Quantidade : "+p.getQuantidade());
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
