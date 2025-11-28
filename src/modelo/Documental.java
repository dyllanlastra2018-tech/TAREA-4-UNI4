package modelo;

public class Documental extends ContenidoAudiovisual {
    private String investigador;

    public Documental(String titulo, String genero, int duracion, String investigador) {
        super(titulo, genero, duracion);
        this.investigador = investigador;
    }

    public String getInvestigador() { return investigador; }
    public void setInvestigador(String investigador) { this.investigador = investigador; }
}
