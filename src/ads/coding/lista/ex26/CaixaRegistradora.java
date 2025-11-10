package ads.coding.lista.ex26;

public class CaixaRegistradora {

    private double totalVendas = 0;

    public void registrarVenda(double valor) {
        totalVendas += valor;
        System.out.println("Venda registrada: R$" + valor);
    }

    public void fecharCaixa() {
        System.out.println("Fechando caixa. Total de vendas: R$" + totalVendas);
    }
}
