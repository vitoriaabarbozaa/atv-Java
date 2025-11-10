package ads.coding.lista.ex11;

public class ControleDeVolume {
	 private int volume;
	    private final int min;
	    private final int max;
	    private boolean mudo;

	    public ControleDeVolume(int min, int max, int volumeInicial) {
	        this.min = min;
	        this.max = max;
	        this.volume = Math.max(min, Math.min(max, volumeInicial));
	        this.mudo = (volume == min);
	    }

	    public void aumentar() {
	        if (!mudo && volume < max) {
	            volume++;
	            System.out.println("Volume aumentado para " + volume);
	        } else if (mudo) {
	            System.out.println("Está mudo. Desative o mudo para ajustar volume.");
	        } else {
	            System.out.println("Volume já no máximo.");
	        }
	    }

	    public void diminuir() {
	        if (volume > min) {
	            volume--;
	            System.out.println("Volume reduzido para " + volume);
	            if (volume == min) mudo = true;
	        } else {
	            System.out.println("Volume já no mínimo.");
	        }
	    }

	    public void setMudo(boolean mudo) {
	        this.mudo = mudo;
	        System.out.println("Mudo: " + mudo);
	    }

	    public int getVolume() {
	        return volume;
	    }

	    public boolean isMudo() {
	        return mudo;
	    }
}
