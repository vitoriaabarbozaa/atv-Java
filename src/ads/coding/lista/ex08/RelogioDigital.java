package ads.coding.lista.ex08;

public class RelogioDigital {
	private int hora;   // 0-23
    private int minuto; // 0-59

    public RelogioDigital(int hora, int minuto) {
        setHorario(hora, minuto);
    }

    public void setHorario(int hora, int minuto) {
        if (hora < 0 || hora > 23) hora = 0;
        if (minuto < 0 || minuto > 59) minuto = 0;
        this.hora = hora;
        this.minuto = minuto;
        System.out.println("Horário ajustado para: " + formatHora());
    }

    public void ajustarMinuto(int deltaMinutos) {
        int totalMinutos = hora * 60 + minuto + deltaMinutos;
        totalMinutos = ((totalMinutos % (24*60)) + (24*60)) % (24*60); // normaliza
        this.hora = totalMinutos / 60;
        this.minuto = totalMinutos % 60;
        System.out.println("Horário agora: " + formatHora());
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public String formatHora() {
        return String.format("%02d:%02d", hora, minuto);
    }
}
