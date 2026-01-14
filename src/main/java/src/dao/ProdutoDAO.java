package src.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

import src.model.Produto;

public class ProdutoDAO {

    private static EntityManagerFactory emf;
    private EntityManager em;

    static {
        emf = Persistence.createEntityManagerFactory("java_crud_basico");
    }

    public ProdutoDAO() {
        em = emf.createEntityManager();
    }

    public void salvar(Produto produto) {
        em.getTransaction().begin();
        em.persist(produto);
        em.getTransaction().commit();
    }

    public Produto buscarPorID(Long id) {
        return em.find(Produto.class, id);
    }

    public List<Produto> listarTodos() {
        return em.createQuery("SELECT p FROM Produto p", Produto.class)
                 .getResultList();
    }

    public Produto atualizar(Produto produto) {
        em.getTransaction().begin();
        Produto atualizado = em.merge(produto);
        em.getTransaction().commit();
        return atualizado;
    }

    public void remover(Long id) {
        Produto produto = buscarPorID(id);
        if (produto != null) {
            em.getTransaction().begin();
            em.remove(produto);
            em.getTransaction().commit();
        }
    }

    public void fechar() {
        em.close();
    }
}
