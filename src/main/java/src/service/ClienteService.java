package src.service;

import java.util.List;

import src.dao.ClienteDAO;
import src.model.Cliente;

public class ClienteService {

	private ClienteDAO clienteDAO;

	public ClienteService() {
		this.clienteDAO = new ClienteDAO();
	}

	public void cadastrarCliente(String nome, String email) {

		if (nome == null || nome.isEmpty()) {
			throw new RuntimeException("Nome do cliente é obrigatorio");
		}

		if (nome == null || nome.isEmpty()) {
			throw new RuntimeException("Email do cliente é obrigatorio");
		}

		Cliente cliente = new Cliente(nome, email);

		clienteDAO.salvar(cliente);

	}

	public Cliente buscarClientePorID(Long id) {
		return clienteDAO.buscarPorID(id);
	}

	public List<Cliente> listarTodos(){
		return clienteDAO.listarTodos();
	}
	
	public void atualizarCliente(Long id, String nome, String email) {

		Cliente cliente = clienteDAO.buscarPorID(id);

		if (cliente == null) {
			throw new RuntimeException("Cliente não encontrado");
		}

		cliente.setNome(nome);
		cliente.setEmail(email);
		clienteDAO.atualizar(cliente);

	}

	
	
	public void removerCliente(long id) {
		clienteDAO.remover(id);
	}
	
	public void fechar() {
		clienteDAO.fechar();
	}
		
}
	
	
