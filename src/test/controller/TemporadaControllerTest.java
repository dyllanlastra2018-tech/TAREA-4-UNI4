package test.controller;

import controlador.TemporadaController;
import modelo.Temporada;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemporadaControllerTest {

    @Test
    void testAgregarTemporada() {
        TemporadaController tc = new TemporadaController();
        tc.agregarTemporada("Breaking Bad", 1, 7);

        assertEquals(1, tc.getTemporadas().size());
        assertEquals("Breaking Bad", tc.getTemporadas().get(0).getSerie());
    }

    @Test
    void testBuscarTemporadaExistente() {
        TemporadaController tc = new TemporadaController();
        tc.agregarTemporada("Stranger Things", 1, 8);

        Temporada t = tc.buscarTemporada("Stranger Things", 1);

        assertNotNull(t);
        assertEquals(8, t.getEpisodios());
    }

    @Test
    void testBuscarTemporadaInexistente() {
        TemporadaController tc = new TemporadaController();

        Temporada t = tc.buscarTemporada("Serie Falsa", 99);

        assertNull(t);
    }

    @Test
    void testListaTemporadasVacia() {
        TemporadaController tc = new TemporadaController();
        assertTrue(tc.getTemporadas().isEmpty());
    }
}
