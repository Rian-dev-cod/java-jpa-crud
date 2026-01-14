package src.service;

import src.dao.ClienteDAO;
import src.dao.PedidoDAO;
import src.dao.ProdutoDAO;
import src.model.Cliente;
import src.model.Pedido;
import src.model.Produto;

public class PedidoService {
	
	private PedidoDAO pedidoDAO;
	private ClienteDAO clienteDAO;
	private ProdutoDAO produtoDAO;
	
	public PedidoService() {
		this.pedidoDAO = new PedidoDAO();
		this.clienteDAO = new ClienteDAO();
		this.produtoDAO = new ProdutoDAO();
		
	}
	
	public Pedido criarPedido(Long clienteID, Long produtoID, Integer quantidade) {
		Cliente cliente = clienteDAO.buscarPorID(clienteID);
		
		if(cliente == null) {
			throw new RuntimeException("Cliente não encontrado");
		}
		
		Produto produto = produtoDAO.buscarPorID(produtoID);
		if(produto == null) {
			throw new RuntimeException("Produto não encontrado");
		}
		
		if(quantidade <= 0) {
			throw new RuntimeException("Quantidade inválida");
		}
		
		Pedido pedido = new Pedido();
		pedido.setCliente(cliente);
		pedido.adcionarItem(produto, quantidade);
		
		pedidoDAO.salvar(pedido);
		return pedido;
		
		
	}
	
	public Pedido buscarPedido(Long id) {
		return pedidoDAO.buscarPorID(id);
	}
	
	public void removePedido(Long id) {
		pedidoDAO.remove(id);
	}
	
	public void fechar() {
		pedidoDAO.fechar();
		clienteDAO.fechar();
		produtoDAO.fechar();
		
	}

}
