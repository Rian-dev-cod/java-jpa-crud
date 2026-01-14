package src.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import src.model.Pedido;

public class PedidoDAO {
	
	private static EntityManagerFactory emf;
	
	private EntityManager em;
	
	static {
		emf = Persistence.createEntityManagerFactory("java_crud_basico");
	}
	

	public PedidoDAO() {
		em = emf.createEntityManager();
	}
	
	public void salvar(Pedido pedido) {
		
		em.getTransaction().begin();
		em.persist(pedido);
		em.getTransaction().commit();
		
	}
	
	public Pedido buscarPorID(Long id) {
		return em.find(Pedido.class, id);
	}
	
	public Pedido atualizar(Pedido pedido) {
		em.getTransaction().begin();
		Pedido p = em.merge(pedido);
		em.getTransaction().commit();
		return p;
		
	}
	
	public void remove(Long id) {
		Pedido pedido = buscarPorID(id);
		
		if(pedido != null) {
			em.getTransaction().begin();
			em.remove(pedido);
			em.getTransaction().commit();
		}
	}
	
	public void fechar() {
		em.close();
		
	}

}
