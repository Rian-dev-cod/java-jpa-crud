package src.service;

import java.math.BigDecimal;
import java.util.List;

import src.dao.ProdutoDAO;
import src.model.PedidoProduto;
import src.model.Produto;

public class ProdutoService {

	
	private ProdutoDAO produtoDAO;
	
	
	public ProdutoService() {
		this.produtoDAO = new ProdutoDAO();
		System.out.println("ProdutoDAO: " + produtoDAO);
	}
	
	
	public void cadastrarProduto(String nome, BigDecimal preco) {
		
		if(nome == null || nome.isEmpty()) {
			throw new RuntimeException("Nome do produto é obrigatorio!");
		}

		if(preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
			throw new RuntimeException("Preço inválido!");
		}
		
		Produto produto = new Produto(nome, preco);
		
		produtoDAO.salvar(produto);
	}
	
	public Produto buscarPorID(Long id) {
		return produtoDAO.buscarPorID(id);
		
	}
	
	public List<Produto> listarTodos() {
		return produtoDAO.listarTodos();
	}
	
	public void atualizarProduto(Long id, String nome, BigDecimal preco) {
		Produto produto = produtoDAO.buscarPorID(id);
		
		if(produto == null) {
			throw new RuntimeException("Produto nçao encontrado");
		}
		
		produto.setNome(nome);
		produto.setPreco(preco);
		produtoDAO.atualizar(produto);
	}
	
	public void removerProduto(Long id) {
		produtoDAO.remover(id);
	}
	
	public void fechar() {
		produtoDAO.fechar();
	}
}
