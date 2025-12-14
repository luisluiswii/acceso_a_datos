package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.IOException;
import java.io.RandomAccessFile;

/*
    Clase: RandomAccessFile
    ----------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite leer y escribir en cualquier posición del archivo.

    ¿CÓMO FUNCIONA?
    - Se abre en modo "r" (solo lectura) o "rw" (lectura/escritura).
    - Métodos como seek(pos) permiten moverse a una posición específica dentro del archivo.
    - readLine() permite leer una línea de texto, aunque no es tan eficiente como otras clases.

    VENTAJAS:
    - Ideal para ficheros binarios o cuando se necesita acceder a posiciones concretas.
    - Permite lectura y escritura en el mismo archivo.

    DESVENTAJAS:
    - No es tan cómodo para leer texto línea por línea.
    - No implementa interfaces como AutoCloseable de forma directa, aunque puede usarse en try-with-resources.
    ----------------------------------------------------------------------------------------------------------------
*/

public class Estilo_RandomAccessFile {
    public static void main(String[] args) {
        // try-with-resources: asegura el cierre automático del archivo al finalizar
        try (RandomAccessFile raf = new RandomAccessFile("archivoEjemplo.txt", "r")) {

            int posicion = 10; // posición deseada (por ejemplo, byte número 10)
            raf.seek(posicion); // mueve el puntero a esa posición

            int byteLeido = raf.read(); // lee el byte en esa posición

            char caracterLeido = (char) byteLeido;


            String linea; // Variable para almacenar cada línea leída

            // Bucle que lee línea por línea hasta el final del archivo
            while ((linea = raf.readLine()) != null) {
                System.out.println(linea + caracterLeido); // Imprime la línea actual
            }

        } catch (IOException e) {
            // Manejo de errores: muestra mensaje si ocurre un problema al leer el archivo
            System.out.println("Hubo un error: " + e.getMessage());
        }
    }
}
