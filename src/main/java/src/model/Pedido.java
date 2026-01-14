package src.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "pedido")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;

	
	@Column(nullable = false)
	private LocalDateTime data;
	
	
	private BigDecimal total = BigDecimal.ZERO;

	@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<PedidoProduto> itens = new ArrayList<>();

	public Pedido() {
		this(LocalDateTime.now());
	}

	public Pedido(LocalDateTime localDateTime) {
		super();
		this.data = localDateTime;
	}

	public void adcionarItem(Produto produto, Integer quantidade) {
		PedidoProduto item = new PedidoProduto();
		item.setPedido(this);
		item.setProduto(produto);
	    item.setQuantidade(quantidade);
	    item.setPrecoUnitario(produto.getPreco());
	    
	    BigDecimal subtotal = produto.getPreco()
                .multiply(BigDecimal.valueOf(quantidade));
	    
	    this.total = this.total.add(subtotal);
        this.itens.add(item);
	    
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}



	public List<PedidoProduto> getItens() {
		return itens;
	}

	public void setItens(List<PedidoProduto> itens) {
		this.itens = itens;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}



	
	
	

}
