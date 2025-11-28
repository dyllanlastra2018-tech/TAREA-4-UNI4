package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Temporada;

public class TemporadaController {

    private List<Temporada> temporadas;

    public TemporadaController() {
        temporadas = new ArrayList<>();
    }

    public void agregarTemporada(String serie, int numero, int episodios) {
        Temporada t = new Temporada(serie, numero, episodios);
        temporadas.add(t);
    }

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    public Temporada buscarTemporada(String serie, int numero) {

        for (Temporada t : temporadas) {
            if (t.getSerie().equalsIgnoreCase(serie) && t.getNumero() == numero) {
                return t;
            }
        }

        return null;
    }
}