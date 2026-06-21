package app;

import model.Colaborador;
import service.GestorPersonas;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        GestorPersonas gestor = new GestorPersonas();
        String rutaArchivo = "resources/colaboradores.txt";

        ArrayList<Colaborador> personal = gestor.leerDesdeArchivo(rutaArchivo);

        System.out.println("--- REGISTRO COMPLETO DE LLANQUIHUE TOUR ---");
        for (Colaborador c : personal) {
            System.out.println(c.toString());
        }


        System.out.println("\n--- FILTRO: SOLO GUÍAS TURÍSTICOS ---");
        for (Colaborador c : personal) {
            if (c.getRol().equalsIgnoreCase("Guia")) {
                System.out.println(c.toString());
            }
        }

        System.out.println("\n--- FILTRO: SOLO OPERADORES ---");
        for (Colaborador c : personal) {
            if (c.getRol().equalsIgnoreCase("Operador")) {
                System.out.println(c.toString());
            }
        }
    }
}