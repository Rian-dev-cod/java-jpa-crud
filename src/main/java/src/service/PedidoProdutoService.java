package src.service;

import java.util.List;

import src.dao.PedidoProdutoDAO;
import src.model.PedidoProduto;

public class PedidoProdutoService {

	private PedidoProdutoDAO pedidoProdutoDAO;
	
	
	public PedidoProdutoService() {
		this.pedidoProdutoDAO = new PedidoProdutoDAO();
	}
	
	public List<PedidoProduto> listarItensPorPedido(Long id){
		return pedidoProdutoDAO.buscarPorPedidoId(id);
	}
	
	public void atualizarQuantidade(Long itemId, Integer NovaQuantidade) {
		PedidoProduto item = pedidoProdutoDAO.buscarPorID(itemId);
		
		if(item == null) {
			throw new RuntimeException("Item do pedido não encontrado");
		}
		
		if(NovaQuantidade <= 0) {
			throw new RuntimeException("Quantidade inválida");
		}
		item.setQuantidade(NovaQuantidade);
		pedidoProdutoDAO.atualizar(item);
		
	}
	
	public void removeItem(Long itemID) {
		pedidoProdutoDAO.remover(itemID);
	}
	
	public void fechar() {
		pedidoProdutoDAO.fechar();
	}
	
	
	
}
