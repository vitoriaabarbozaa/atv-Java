package ads.coding.lista.ex29;

public class TanqueDeAgua {

    private int nivelAtual = 0;
    private int capacidadeMaxima;

    public TanqueDeAgua(int capacidade) {
        capacidadeMaxima = capacidade;
    }

    public void encher(int quantidade) {
        if (nivelAtual + quantidade > capacidadeMaxima) {
            nivelAtual = capacidadeMaxima;
            System.out.println("Tanque cheio! Nível: " + nivelAtual);
        } else {
            nivelAtual += quantidade;
            System.out.println("Tanque enchendo... Nível: " + nivelAtual);
        }
    }

    public void esvaziar(int quantidade) {
        if (nivelAtual - quantidade < 0) {
            nivelAtual = 0;
            System.out.println("Tanque vazio! Nível: " + nivelAtual);
        } else {
            nivelAtual -= quantidade;
            System.out.println("Tanque esvaziando... Nível: " + nivelAtual);
        }
    }
}
