package modelo;

public class Temporada {

    private String serie;
    private int numero;
    private int episodios;

    public Temporada(String serie, int numero, int episodios) {
        this.serie = serie;
        this.numero = numero;
        this.episodios = episodios;
    }

    public String getSerie() {
        return serie;
    }

    public int getNumero() {
        return numero;
    }

    public int getEpisodios() {
        return episodios;
    }
}