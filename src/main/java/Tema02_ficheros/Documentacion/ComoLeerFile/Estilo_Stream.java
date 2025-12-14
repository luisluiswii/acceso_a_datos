package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.stream.*;

/*
    Clase: Stream
    ---------------------------------------------------------------------
    ¿QUÉ ES?
    - Devuelve un Stream<String> con las líneas del archivo.
    - Utiliza programación funcional para procesar datos de forma declarativa.

    ¿CÓMO FUNCIONA?
    - La clase Files tiene el método0 lines() que devuelve un Stream de líneas.
    - Este Stream se puede recorrer con métodos como forEach(), map(), filter(), etc.
    - No carga todo0 el archivo en memoria, sino que lee línea por línea bajo demanda.

    DIFERENCIA CON BufferedReader:
    - Ambos leen línea por línea.
    - BufferedReader usa un enfoque imperativo (while, readLine).
    - Stream usa un enfoque funcional (forEach, filter).
    - Stream permite aplicar transformaciones y filtros de forma más concisa.
    - Ambos son eficientes, pero Stream es más expresivo si conoces programación funcional.

    VENTAJAS:
    - Muy flexible para aplicar filtros y transformaciones.
    - Mejor para archivos grandes que readAllLines (que sí carga todo0 en memoria).
    - Compatible con expresiones lambda.

    DESVENTAJAS:
    - Requiere conocimientos de programación funcional.
    - Menos intuitivo si vienes de estructuras imperativas tradicionales.
*/

public class Estilo_Stream {
    public static void main(String[] args) {
        // try-with-resources: cierra automáticamente el Stream al finalizar
        try (Stream<String> stream = Files.lines(Paths.get("ejemploArchivo.txt"))) {

            // Recorre cada línea del archivo y la imprime
            stream.forEach(System.out::println);

        } catch (IOException e) {
            // Manejo de errores: muestra mensaje si ocurre un problema al leer el archivo
            System.out.println("Hubo un error: " + e.getMessage());
        }
    }
}
