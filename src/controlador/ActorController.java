package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Actor;

public class ActorController {

    private List<Actor> actores;

    public ActorController() {
        actores = new ArrayList<>();
    }

    public void agregarActor(String nombre, int edad) {
        Actor a = new Actor(nombre.trim());
        actores.add(a);
    }

    public List<Actor> getActores() {
        return actores;
    }

    public Actor buscarActor(String nombre) {

        for (Actor a : actores) {
            if (a.getNombre().trim().equalsIgnoreCase(nombre.trim())) {
                return a;
            }
        }

        return null;
    }
}