package Principal;

import controlador.ContenidoController;
import modelo.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContenidoController ctrl = new ContenidoController();
        Scanner sc = new Scanner(System.in);

        ctrl.cargarContenidosCSV("contenidos.csv");

        boolean salir = false;
        while (!salir) {
            System.out.println("\n MENÚ ");
            System.out.println("1. Mostrar Contenidos");
            System.out.println("2. Mostrar Actores");
            System.out.println("3. Agregar Contenido");
            System.out.println("4. Agregar Actor");
            System.out.println("5. Eliminar Contenido");
            System.out.println("6. Eliminar Actor");
            System.out.println("7. Guardar y Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine();

            switch (op) {
                case "1":
                    for (int i = 0; i < ctrl.getContenidos().size(); i++) {
                        ContenidoAudiovisual c = ctrl.getContenidos().get(i);
                        if (c instanceof Documental) {
                            Documental d = (Documental)c;
                            System.out.println((i+1) + ". Doc: " + d.getTitulo() + ", " + d.getGenero() + ", " + d.getDuracion() + " min, Investigador: " + d.getInvestigador());
                        } else {
                            System.out.println((i+1) + ". Película: " + c.getTitulo() + ", " + c.getGenero() + ", " + c.getDuracion() + " min");
                        }
                    }
                    break;
                case "2":
                    for (int i = 0; i < ctrl.getActores().size(); i++) {
                        System.out.println((i+1) + ". " + ctrl.getActores().get(i).getNombre());
                    }
                    break;
                case "3":
                    System.out.print("Título: "); String t = sc.nextLine();
                    System.out.print("Género: "); String g = sc.nextLine();
                    System.out.print("Duración: "); int dur = Integer.parseInt(sc.nextLine());
                    System.out.print("Es documental? (s/n): "); String esDoc = sc.nextLine();
                    if (esDoc.equalsIgnoreCase("s")) {
                        System.out.print("Investigador: "); String inv = sc.nextLine();
                        ctrl.agregarContenido(new Documental(t, g, dur, inv));
                    } else {
                        ctrl.agregarContenido(new Pelicula(t, g, dur));
                    }
                    break;
                case "4":
                    System.out.print("Nombre actor: "); String nom = sc.nextLine();
                    ctrl.agregarActor(new Actor(nom));
                    break;
                case "5":
                    System.out.print("Número contenido a eliminar: "); int idx = Integer.parseInt(sc.nextLine()) - 1;
                    ctrl.eliminarContenido(idx);
                    break;
                case "6":
                    System.out.print("Número actor a eliminar: "); int iAct = Integer.parseInt(sc.nextLine()) - 1;
                    ctrl.eliminarActor(iAct);
                    break;
                case "7":
                    ctrl.guardarContenidosCSV("contenidos.csv");
                    System.out.println("Guardado y saliendo...");
                    salir = true;
                    break;
                default: System.out.println("Opción inválida");
            }
        }
        sc.close();
    }
}
