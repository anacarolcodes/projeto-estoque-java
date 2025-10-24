package entities;

public class Product {
	private int codigo;
	private String nome;
	private int quantidade;
	private double precoUnid;
	private int addStock;
	private int removeStock;
	
	public Product() {
	}
	
	public Product(int codigo, String nome, double precoUnid) {
		this.codigo = codigo;
		this.nome = nome;
		this.precoUnid = precoUnid;
	}

	public Product(int codigo, String nome, int quantidade, double precoUnid) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.quantidade = quantidade;
		this.precoUnid = precoUnid;
	}
	public int getAddStock() {
		return addStock;
	}

	public int getRemoveStock() {
		return removeStock;
	}

	public int getCodigo() {
		return codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getQuantidade() {
		return quantidade;
	}
	
	public void setQuantidade(int quantidade) {
	 this.quantidade = quantidade;
	}

	public double getPrecoUnid() {
		return precoUnid;
	}
	
	public double getTotalValue() {
		return precoUnid * quantidade;
	}

	public void setPrecoUnid(double precoUnid) {
		this.precoUnid = precoUnid;
	}
	
	public int addStock(int amount) {
		quantidade += amount;
		return quantidade;
	}
	
	public int removeStock(int amount) {
		if(amount < quantidade) {
			quantidade -= amount;
			return quantidade;
		}
		else {
			System.out.println("Não há quantidade suficiente pra remoção"); 
		}
		return amount;
	}
		
	public String toString() {
		return "Código: "
				+ codigo 
				+ ", "
				+"Nome: "
				+nome
				+ ", "
				+ "Preço: "
				+ ", "
				+ precoUnid
				+ ", "
				+"Quantidade: "
				+ ", "
				+ quantidade
				+ ", "
				+ "Valor total: "
				+ "R$ " + String.format("%.2f", getTotalValue());
				
		
	}
}
