package ads.coding.lista.ex21;

public class PedidoDeLanche {

    private String tamanho;
    private boolean queijoExtra;
    private boolean bacon;
    private double precoBase = 10.0;

    public PedidoDeLanche(String tamanho, boolean queijoExtra, boolean bacon) {
        this.tamanho = tamanho;
        this.queijoExtra = queijoExtra;
        this.bacon = bacon;
    }

    public double calcularPreco() {
        double preco = precoBase;
        if(tamanho.equalsIgnoreCase("grande")) preco += 5;
        if(queijoExtra) preco += 2;
        if(bacon) preco += 3;
        return preco;
    }

    public void mostrarPedido() {
        System.out.println("Pedido: " + tamanho + ", Queijo Extra: " + queijoExtra + ", Bacon: " + bacon + ", Preço: R$" + calcularPreco());
    }
}
