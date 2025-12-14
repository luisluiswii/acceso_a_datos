package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/*
    Clase: DataOutputStream
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite escribir datos primitivos (int, double, boolean, etc.) en formato binario.
    - Encapsula un OutputStream como FileOutputStream para facilitar la escritura de tipos básicos.

    ¿CÓMO FUNCIONA?
    - Se crea un objeto DataOutputStream asociado a un FileOutputStream.
    - Se usan métodos como writeInt(), writeDouble(), writeUTF(), etc.
    - Los datos se guardan en formato binario, no legible directamente como texto.

    VENTAJAS:
    - Ideal para guardar datos estructurados en binario.
    - Compatible con DataInputStream para lectura posterior.
    - Evita errores de conversión manual entre tipos.

    DESVENTAJAS:
    - No legible como texto plano.
    - Requiere conocer el orden y tipo de datos al leer.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_DataOutputStream {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("archivo6.dat"))) {

            // Escribe un entero
            dos.writeInt(32);

            // Escribe un número decimal
            dos.writeDouble(3.1416);

            // Escribe una cadena en formato UTF
            dos.writeUTF("Hola Jose");

            // Escribe un valor booleano
            dos.writeBoolean(true);

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
