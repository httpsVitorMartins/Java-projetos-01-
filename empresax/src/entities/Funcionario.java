package entities;

public class Funcionario {
	private String nome;
	private Float vlr_hr;
	private Integer hrs;
	
	public Funcionario(String nome, Float vlr_hr, Integer hrs) {
		this.nome = nome;
		this.vlr_hr = vlr_hr;
		this.hrs = hrs;
	}
	public Funcionario() {
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Float getVlr_hr() {
		return vlr_hr;
	}
	public void setVlr_hr(Float vlr_hr) {
		this.vlr_hr = vlr_hr;
	}
	public Integer getHrs() {
		return hrs;
	}
	public void setHrs(Integer hrs) {
		this.hrs = hrs;
	}
	
	public double Pagamento() {
		return hrs * vlr_hr;
	}
	
}
