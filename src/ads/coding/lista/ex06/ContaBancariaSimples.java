package ads.coding.lista.ex06;

public class ContaBancariaSimples {
	private String titular;
	private double saldo;
	
	public ContaBancariaSimples(String titular, double saldoInicial) {
		this.titular = titular;
		this.saldo = saldoInicial;
	}
	
	public void depositar(double valor) {
		if (valor > 0) saldo += valor;
		System.out.println("Deposito R$" + valor + " -> Saldo: R$" + saldo);
	}
	
	public boolean sacar(double valor) {
		if (valor <= saldo) {
			saldo -= valor;
			System.out.println("Saque: R$" + valor + " -> Saldo R$" + saldo);
			return true;
		} else {
			System.out.println("Saque de  R$" + valor + " negado. Saldo Insuficiente. Saldo atual: R$" + saldo);
			return false;
		}
	}
	
	public String getTitular() {
		return titular;
	}
	
	public double getSaldo() {
		return saldo;
	}
}
