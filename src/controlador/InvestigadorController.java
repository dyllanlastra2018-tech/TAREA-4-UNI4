package controlador;

import modelo.Investigador;
import java.util.ArrayList;
import java.util.List;

public class InvestigadorController {

    private List<Investigador> investigadores;

    public InvestigadorController() {
        this.investigadores = new ArrayList<>();
    }

    public void agregarInvestigador(String nombre, int edad) {
        investigadores.add(new Investigador(nombre, edad));
    }

    public Investigador buscarInvestigador(String nombre) {
        for (Investigador i : investigadores) {
            if (i.getNombre().equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return null;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }
}
