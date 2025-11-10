package ads.coding.lista.ex16;

public class Impressora {
	private int tinta;
    private int papel;

    public Impressora(int tinta, int papel) {
        this.tinta = tinta;
        this.papel = papel;
    }

    public int getTinta() { return tinta; }
    public int getPapel() { return papel; }

    public void imprimir() {
        if (tinta > 0 && papel > 0) {
            tinta--;
            papel--;
            System.out.println("Impressão realizada com sucesso!");
        } else {
            System.out.println("Erro: sem tinta ou papel.");
        }
    }

    public void reabastecer(int tinta, int papel) {
        this.tinta += tinta;
        this.papel += papel;
    }
}

