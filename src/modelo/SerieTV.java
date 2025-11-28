package modelo;

import java.util.List;

public class SerieTV extends ContenidoAudiovisual {
    private List<Temporada> temporadas;

    public SerieTV(String titulo, String genero, int duracion, List<Temporada> temporadas) {
        super(titulo, genero, duracion);
        this.temporadas = temporadas;
    }

    public List<Temporada> getTemporadas() { return temporadas; }
    public void setTemporadas(List<Temporada> temporadas) { this.temporadas = temporadas; }
}
