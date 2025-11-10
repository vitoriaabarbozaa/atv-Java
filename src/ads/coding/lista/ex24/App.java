package ads.coding.lista.ex24;

public class App {

    public static void main(String[] args) {
        Cofre c = new Cofre();
        c.abrir("0000"); // senha errada
        c.abrir("1234"); // senha correta
        c.alterarSenha("5678");
        c.abrir("5678"); // testando nova senha
    }
}
