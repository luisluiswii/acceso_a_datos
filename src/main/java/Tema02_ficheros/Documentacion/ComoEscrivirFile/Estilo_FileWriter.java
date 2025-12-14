package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.FileWriter;
import java.io.IOException;

/*
    Clase: FileWriter
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite escribir caracteres en un archivo de texto.
    - Por defecto, sobrescribe el contenido del archivo.

    ¿CÓMO FUNCIONA?
    - Se crea un objeto FileWriter con la ruta del archivo.
    - Se usa el método0 write() para escribir texto.
    - Se debe cerrar con close() para guardar los cambios.

    VENTAJAS:
    - Simple y directo.
    - Ideal para escribir texto plano.

    DESVENTAJAS:
    - No es eficiente para grandes volúmenes.
    - No permite escribir línea por línea fácilmente.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_FileWriter {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (FileWriter fw = new FileWriter("archivo1.txt")) {

            // Escribe una línea de texto en el archivo, con salto de línea
            fw.write("Hola Jose\n");

            // Escribe otra línea sin salto (se quedará en la misma línea si no se añade \n)
            fw.write("Esto es FileWriter");

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
