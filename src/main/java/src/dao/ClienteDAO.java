package src.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import src.model.Cliente;
import src.model.Produto;

public class ClienteDAO {

	private static EntityManagerFactory emf;
	
	private EntityManager em;
	
	static {
		emf = Persistence.createEntityManagerFactory("java_crud_basico");
	}
	
	public ClienteDAO() {
		em = emf.createEntityManager();
	}
	
	public void salvar(Cliente cliente) {
		em.getTransaction().begin();
		em.persist(cliente);
		em.getTransaction().commit();
		
	}
	
	public Cliente buscarPorID(Long id) {
		return em.find(Cliente.class, id);
	}
	
	public List<Cliente> listarTodos() {
        return em.createQuery("SELECT p FROM Cliente p", Cliente.class)
                 .getResultList();
    }
	
	public Cliente atualizar(Cliente cliente) {
		em.getTransaction().begin();
		Cliente c = em.merge(cliente);
		em.getTransaction().commit();
		return c;
	}
	
	
	public void remover(Long id) {
		Cliente cliente = buscarPorID(id);
		if(cliente != null) {
			em.getTransaction().begin();
			em.remove(cliente);
			em.getTransaction().commit();
		}
	}
	
	public void fechar() {
		em.close();
	}
	
}
