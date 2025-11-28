package controlador;

import modelo.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ContenidoController {

    private List<ContenidoAudiovisual> contenidos;
    private List<Actor> actores;

    public ContenidoController() {
        this.contenidos = new ArrayList<>();
        this.actores = new ArrayList<>();
    }

    public void agregarContenido(ContenidoAudiovisual c) {
        if (c != null) contenidos.add(c);
    }
    public void eliminarContenido(int index) {
        if (index >= 0 && index < contenidos.size()) contenidos.remove(index);
    }
    public List<ContenidoAudiovisual> getContenidos() { return contenidos; }
    public void agregarActor(Actor a) {
        if (a != null) actores.add(a);
    }
    public void eliminarActor(int index) {
        if (index >= 0 && index < actores.size()) actores.remove(index);
    }
    public List<Actor> getActores() { return actores; }
    public void cargarContenidosCSV(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");

                if (d.length == 4) {
                    Documental doc = new Documental(d[0], d[1], Integer.parseInt(d[2]), d[3]);
                    contenidos.add(doc);
                } else {
                    Pelicula p = new Pelicula(d[0], d[1], Integer.parseInt(d[2]));
                    contenidos.add(p);
                }
            }
        } catch (Exception e) { System.out.println("No se pudo leer CSV: " + e.getMessage()); }
    }

    public void guardarContenidosCSV(String ruta) {
        try (FileWriter fw = new FileWriter(ruta)) {
            for (ContenidoAudiovisual c : contenidos) {
                if (c instanceof Documental) {
                    Documental d = (Documental)c;
                    fw.write(d.getTitulo() + "," + d.getGenero() + "," + d.getDuracion() + "," + d.getInvestigador() + "\n");
                } else {
                    fw.write(c.getTitulo() + "," + c.getGenero() + "," + c.getDuracion() + "\n");
                }
            }
        } catch (IOException e) { System.out.println("Error guardando CSV: " + e.getMessage()); }
    }
}

