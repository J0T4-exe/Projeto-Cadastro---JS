package programa;

public class Cliente {
	private int idCliente;
	private String nomeCliente;
	private String emailCliente;
	private int idadeCliente;
	
	
	public Cliente() {
	}
	
	@Override
	public String toString() {
		return "Cliente [idCliente=" + idCliente + ", nomeCliente=" + nomeCliente + ", emailCliente=" + emailCliente
				+ ", idadeCliente=" + idadeCliente + "]";
	}

	public int getIdCliente() {
		return idCliente;
	}
	public String getNomeCliente() {
		return nomeCliente;
	}
	public String getEmailCliente() {
		return emailCliente;
	}
	public int getIdadeCliente() {
		return idadeCliente;
	}
	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}
	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}
	public void setEmailCliente(String emailCliente) {
		this.emailCliente = emailCliente;
	}
	public void setIdadeCliente(int idadeCliente) {
		this.idadeCliente = idadeCliente;
	}
	
}
