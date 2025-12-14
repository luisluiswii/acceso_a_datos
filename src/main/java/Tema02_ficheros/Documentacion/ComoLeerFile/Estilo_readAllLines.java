package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/*
    Método0 readAllLines de la clase Files:
    --------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Método0 de la clase Files (del paquete java.nio.file) que lee todas las
      líneas de un archivo y las devuelve como una lista (List<String>).

    ¿CÓMO FUNCIONA?
    - Carga todo0 el archivo de golpe en memoria.
    - Devuelve una lista donde cada elemento representa una línea del archivo.

    VENTAJAS:
    - Muy fácil de usar.
    - Ideal para archivos pequeños y medianos.

    DESVENTAJAS:
    - No recomendable para archivos muy grandes, ya que puede consumir mucha memoria.
    --------------------------------------------------------------------------------------
*/

public class Estilo_readAllLines {
    public static void main(String[] args) {

        try {
            // Lee todas las líneas del archivo y las guarda en una lista
            List<String> lines = Files.readAllLines(Paths.get("ejemploArchivo.txt"));

            // Recorre la lista e imprime cada línea
            for (String line : lines) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Hubo un error: " + e.getMessage());
        }
    }
}
