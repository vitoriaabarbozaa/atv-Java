package ads.coding.lista.ex12;

public class Cronometro {
	  private long startTime;      // ms
	    private long elapsedMillis;  // acumulado em ms
	    private boolean rodando;

	    public Cronometro() {
	        this.elapsedMillis = 0;
	        this.rodando = false;
	    }

	    public void iniciar() {
	        if (!rodando) {
	            startTime = System.currentTimeMillis();
	            rodando = true;
	            System.out.println("Cronômetro iniciado.");
	        }
	    }

	    public void parar() {
	        if (rodando) {
	            long now = System.currentTimeMillis();
	            elapsedMillis += now - startTime;
	            rodando = false;
	            System.out.println("Cronômetro parado. Tempo acumulado: " + getTempoDecorridoSegundos() + " s");
	        }
	    }

	    public void zerar() {
	        elapsedMillis = 0;
	        rodando = false;
	        startTime = 0;
	        System.out.println("Cronômetro zerado.");
	    }

	    public double getTempoDecorridoSegundos() {
	        long total = elapsedMillis;
	        if (rodando) total += System.currentTimeMillis() - startTime;
	        return total / 1000.0;
	    }

	    public boolean isRodando() {
	        return rodando;
	    }
}
