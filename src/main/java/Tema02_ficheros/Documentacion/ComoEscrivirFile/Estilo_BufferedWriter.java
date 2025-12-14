package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/*
    Clase: BufferedWriter
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que mejora el rendimiento de escritura usando un buffer.
    - Encapsula FileWriter para escribir bloques más grandes.

    ¿CÓMO FUNCIONA?
    - Se usa write() para escribir texto.
    - Se puede usar newLine() para saltos de línea.
    - Se recomienda cerrar con try-with-resources.

    VENTAJAS:
    - Más eficiente que FileWriter.
    - Permite escribir línea por línea fácilmente.

    DESVENTAJAS:
    - Solo para texto plano.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_BufferedWriter {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("archivo2.txt"))) {

            // Escribe una línea de texto
            bw.write("Hola Jose");

            // Inserta un salto de línea
            bw.newLine();

            // Escribe otra línea
            bw.write("Esto es BufferedWriter");

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
