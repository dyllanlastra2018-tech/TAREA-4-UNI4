package test.controller;

import controlador.ContenidoController;
import modelo.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContenidoControllerTest {

    @Test
    void testAgregarPelicula() {
        ContenidoController ctrl = new ContenidoController();
        Pelicula peli = new Pelicula("Avatar", "Acción", 162);
        ctrl.agregarContenido(peli);

        assertEquals(1, ctrl.getContenidos().size());
        assertTrue(ctrl.getContenidos().get(0) instanceof Pelicula);
        assertEquals("Avatar", ctrl.getContenidos().get(0).getTitulo());
    }

    @Test
    void testAgregarDocumental() {
        ContenidoController ctrl = new ContenidoController();
        Documental doc = new Documental("Planeta Tierra", "Naturaleza", 50, "David Attenborough");
        ctrl.agregarContenido(doc);

        assertEquals(1, ctrl.getContenidos().size());
        assertTrue(ctrl.getContenidos().get(0) instanceof Documental);
        assertEquals("David Attenborough", ((Documental) ctrl.getContenidos().get(0)).getInvestigador());
    }

    @Test
    void testEliminarContenido() {
        ContenidoController ctrl = new ContenidoController();
        Pelicula peli = new Pelicula("Inception", "Sci-Fi", 148);
        ctrl.agregarContenido(peli);

        ctrl.eliminarContenido(0);
        assertTrue(ctrl.getContenidos().isEmpty());
    }

    @Test
    void testAgregarActor() {
        ContenidoController ctrl = new ContenidoController();
        Actor a = new Actor("Leonardo DiCaprio");
        ctrl.agregarActor(a);

        assertEquals(1, ctrl.getActores().size());
        assertEquals("Leonardo DiCaprio", ctrl.getActores().get(0).getNombre());
    }

    @Test
    void testEliminarActor() {
        ContenidoController ctrl = new ContenidoController();
        Actor a = new Actor("Jennifer Lawrence");
        ctrl.agregarActor(a);

        ctrl.eliminarActor(0);
        assertTrue(ctrl.getActores().isEmpty());
    }
}
