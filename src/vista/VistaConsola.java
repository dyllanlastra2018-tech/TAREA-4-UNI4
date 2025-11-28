package vista;

import controlador.ContenidoController;

public class VistaConsola implements Vista {
    private final ContenidoController controller;

    public VistaConsola(ContenidoController controller) {
        this.controller = controller;
    }

    @Override
    public void iniciar() {
        mostrarBanner();
        menuPrincipal();
    }
    
    private void mostrarBanner() {
        System.out.println("SISTEMA DE GESTIÓN DE CONTENIDO AUDIOVISUAL");
    }
    
    private void menuPrincipal() {
        System.out.println("\n MENÚ PRINCIPAL ");
        System.out.println("1. Mostrar Contenidos Cargados");
        System.out.println("2. Guardar Cambios y Salir");

        if (controller.getContenidos().size() > 0) {
             System.out.println("Contenidos disponibles: " + controller.getContenidos().size());
        }
        System.out.println("\n");
    }
}