package test.controller;

import controlador.InvestigadorController;
import modelo.Investigador;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvestigadorControllerTest {

    @Test
    void testAgregarInvestigador() {
        InvestigadorController ic = new InvestigadorController();
        ic.agregarInvestigador("David Attenborough", 93);

        assertEquals(1, ic.getInvestigadores().size());
        assertEquals("David Attenborough", ic.getInvestigadores().get(0).getNombre());
    }

    @Test
    void testBuscarInvestigadorExistente() {
        InvestigadorController ic = new InvestigadorController();
        ic.agregarInvestigador("Jeff Orlowski", 38);

        Investigador i = ic.buscarInvestigador("Jeff Orlowski");

        assertNotNull(i);
        assertEquals(38, i.getEdad());
    }

    @Test
    void testBuscarInvestigadorInexistente() {
        InvestigadorController ic = new InvestigadorController();

        Investigador i = ic.buscarInvestigador("Nadie");

        assertNull(i);
    }

    @Test
    void testListaInvestigadoresVacia() {
        InvestigadorController ic = new InvestigadorController();
        assertTrue(ic.getInvestigadores().isEmpty());
    }
}
