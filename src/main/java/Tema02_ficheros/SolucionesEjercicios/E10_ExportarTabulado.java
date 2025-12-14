package Tema02_ficheros.SolucionesEjercicios;/*
 * José Manuel Ruiz
 * Ilerna
 */



import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class E10_ExportarTabulado {
    public static void main(String[] args) {
        String[][] datos = {
            {"Ana",  "Programadora",   "2000"},
            {"Luis", "Administrador",  "1800"},
            {"Marta","Diseñadora",     "1950"}
        };
        try (PrintWriter pw = new PrintWriter(new FileWriter("empleados.txt"))) {
            pw.printf("%-12s %-15s %s%n", "Nombre", "Puesto", "Salario");
            pw.println("-------------------------------------------");
            for (String[] fila : datos) {
                pw.printf("%-12s %-15s %s%n", fila[0], fila[1], fila[2]);
            }
            System.out.println("Generado empleados.txt");
        } catch (IOException e) {
            System.out.println("Error escribiendo empleados.txt: " + e.getMessage());
        }
    }
}
