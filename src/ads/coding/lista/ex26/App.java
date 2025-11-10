package ads.coding.lista.ex26;

public class App {

    public static void main(String[] args) {
        CaixaRegistradora caixa1 = new CaixaRegistradora();
        CaixaRegistradora caixa2 = new CaixaRegistradora();

        caixa1.registrarVenda(50);
        caixa1.registrarVenda(30);
        caixa1.fecharCaixa();

        caixa2.registrarVenda(100);
        caixa2.registrarVenda(25);
        caixa2.fecharCaixa();
    }
}
