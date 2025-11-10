package ads.coding.lista.ex06;

public class App {
	public static void main(String[] args) {
		ContaBancariaSimples conta = new ContaBancariaSimples("Vitoria", 500);
		
		conta.sacar(200); // tentativa valida de saque
		conta.sacar(400); // tentativa negada de saque
		
		//deposito e tentativa valida de saque
		conta.depositar(500);
		conta.sacar(400);
		
		System.out.println("Titular: " + conta.getTitular() + "| Saldo atual: R$" + conta.getSaldo());
	}
}
