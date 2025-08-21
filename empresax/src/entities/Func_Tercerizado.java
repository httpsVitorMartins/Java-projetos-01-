package entities;

public class Func_Tercerizado extends Funcionario {
	private Double adicional;

	public Func_Tercerizado() {
		super();
	}
	public Func_Tercerizado(String nome, Float vlr_hr, Integer hrs, Double adicional) {
		super(nome, vlr_hr, hrs);
		this.adicional = adicional;
	}
	public Double getAdicional() {
		return adicional;
	}
	public void setAdicional(Double adicional) {
		this.adicional = adicional;
	}
	@Override
	public double Pagamento() {
		return super.Pagamento()+ adicional *1.1;
		
	}
}
