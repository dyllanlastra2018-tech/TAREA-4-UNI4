package test.controller;

import controlador.ActorController;
import modelo.Actor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ActorControllerTest {

    @Test
    void testAgregarActor() {
        ActorController ac = new ActorController();
        ac.agregarActor("Leonardo DiCaprio", 48);

        assertEquals(1, ac.getActores().size());
        assertEquals("Leonardo DiCaprio", ac.getActores().get(0).getNombre());
    }

    @Test
    void testBuscarActor() {
        ActorController ac = new ActorController();
        ac.agregarActor("Jennifer Lawrence", 33);

        Actor a = ac.buscarActor("Jennifer Lawrence");

        assertNotNull(a);
    }

    @Test
    void testListaActoresVacia() {
        ActorController ac = new ActorController();
        assertTrue(ac.getActores().isEmpty());
    }
}
