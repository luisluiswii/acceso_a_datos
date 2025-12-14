package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.IOException;
import java.io.RandomAccessFile;

/*
    Clase: RandomAccessFile
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite leer y escribir en cualquier posición de un archivo.
    - Soporta acceso aleatorio (no secuencial), ideal para modificar partes específicas del archivo.

    ¿CÓMO FUNCIONA?
    - Se crea un objeto RandomAccessFile indicando el modo: "r" (solo lectura) o "rw" (lectura y escritura).
    - Se puede mover el puntero del archivo con seek(pos).
    - Se pueden usar métodos como writeInt(), writeUTF(), writeBytes(), etc.

    VENTAJAS:
    - Permite modificar datos sin reescribir todo0 el archivo.
    - Ideal para archivos binarios estructurados o bases de datos simples.

    DESVENTAJAS:
    - No es tan intuitivo como otras clases.
    - Requiere conocer la estructura exacta del archivo.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_RandomAccessFile {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (RandomAccessFile raf = new RandomAccessFile("archivo8.dat", "rw")) {

            // Escribe una cadena en la posición inicial
            raf.writeUTF("Hola Jose");

            // Escribe un número entero
            raf.writeInt(2025);

            // Mueve el puntero al inicio del archivo
            raf.seek(0);

            // Sobrescribe los primeros caracteres
            raf.writeUTF("Hey!");

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
