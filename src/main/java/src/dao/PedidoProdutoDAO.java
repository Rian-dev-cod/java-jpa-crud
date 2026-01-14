package src.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import src.model.PedidoProduto;

public class PedidoProdutoDAO {

	private static EntityManagerFactory emf;
	
	private static EntityManager em;
	
	static {
		emf = Persistence.createEntityManagerFactory("java_crud_basico");
	}
	
	public PedidoProdutoDAO() {
		em = emf.createEntityManager();
	}
	
	public void salvar(PedidoProduto item) {
		em.getTransaction().begin();
        em.persist(item);
        em.getTransaction().commit();
	}
	
	public PedidoProduto buscarPorID(Long id) {
		return em.find(PedidoProduto.class, id);
	}
	
	public List<PedidoProduto> buscarPorPedidoId(Long pedidoId){
		TypedQuery<PedidoProduto> query = em.createQuery(
	            "SELECT pp FROM PedidoProduto pp WHERE pp.pedido.id = :pedidoId",
	            PedidoProduto.class
	        );
		
		query.setParameter("pedidoId", pedidoId);
        return query.getResultList();
	}

	public PedidoProduto atualizar(PedidoProduto item) {
        em.getTransaction().begin();
        PedidoProduto atualizado = em.merge(item);
        em.getTransaction().commit();
        return atualizado;
    }

    public void remover(Long id) {
        PedidoProduto item = buscarPorID(id);
        if (item != null) {
            em.getTransaction().begin();
            em.remove(item);
            em.getTransaction().commit();
        }
    }

    public void fechar() {
        em.close();
    }

	
}
