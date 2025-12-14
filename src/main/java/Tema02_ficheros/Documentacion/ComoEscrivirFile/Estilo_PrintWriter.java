package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.PrintWriter;
import java.io.IOException;

/*
    Clase: PrintWriter
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite escribir texto con formato, como System. Out.
    - Ideal para escribir datos tabulados o con formato.

    ¿CÓMO FUNCIONA?
    - Se usa print(), println(), printf().
    - Se puede escribir texto, números, booleanos, etc.

    VENTAJAS:
    - Muy flexible.
    - Permite formato como printf().

    DESVENTAJAS:
    - No tan eficiente como BufferedWriter.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_PrintWriter {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (PrintWriter pw = new PrintWriter("archivo3.txt")) {

            // Escribe una línea con salto de línea
            pw.println("Hola Jose");

            // Escribe una línea con formato
            pw.printf("Edad: %d años\n", 32);

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
