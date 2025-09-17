package Metodo_construtor;

public class Consulta {
	private String data;
	private String nomePaciente;
	private String nomeDentista;

	public Consulta(String nomePaciente, String nomeDentista, String data) {
		this.nomePaciente = nomePaciente;
		this.nomeDentista = nomeDentista;
		this.data = data ;
	}

	public Consulta(String nomeDentista, String nomePaciente) {
		this.nomeDentista = nomeDentista;
		this.nomePaciente = nomePaciente;
	}

	public Consulta(String data) {
		this.data = data;

	}

	public String getNomeDentista() {
		return nomeDentista;
	}

	public void setNomeDentista(String nomeDentista) {
		this.nomeDentista = nomeDentista;
	}

	public String getNomePaciente() {
		return nomePaciente;
	}

	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

}
