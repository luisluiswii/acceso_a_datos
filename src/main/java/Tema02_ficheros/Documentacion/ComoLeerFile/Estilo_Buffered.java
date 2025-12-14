package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*
    Clase: BufferedReader
    ------------------------------------------------------------------------------------------------------------
    CONOCIMIENTO PREVIO:
    Un buffer en programación es una zona de memoria temporal que almacena datos mientras se transfieren
    entre dos lugares (por ejemplo, del disco a la memoria). Actúa como una “sala de espera” que mejora
    la eficiencia del sistema.

    ¿QUÉ ES?
    - FileReader: clase que permite leer archivos de texto carácter por carácter.
    - BufferedReader: clase que encapsula FileReader para leer bloques grandes en memoria, lo que mejora
      el rendimiento y permite usar métodos como readLine().

    ¿CÓMO FUNCIONA?
    - BufferedReader usa un buffer interno para reducir el número de accesos al disco.
    - El método0 readLine() devuelve una línea completa como un String.
    - Se recomienda usar try-with-resources para cerrar el archivo automáticamente.

    VENTAJAS:
    - Muy eficiente para archivos grandes.
    - Permite leer línea por línea fácilmente.
    - Compatible con estructuras de control como bucles.

    DESVENTAJAS:
    - Solo sirve para archivos de texto plano.
    - Requiere manejo de excepciones (IOException).
    ---------------------------------------------------------------------------------------------------------
*/

public class Estilo_Buffered {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (BufferedReader br = new BufferedReader(new FileReader("ejemploArchivo.txt"))) {

            String line; // Variable para almacenar cada línea leída

            // Bucle que lee línea por línea hasta que no haya más (readLine() devuelve null al final)
            while ((line = br.readLine()) != null) {
                System.out.println(line); // Imprime la línea actual
                int a= Integer.parseInt(br.readLine());

            }

        } catch (IOException e) {
            System.out.println("Hubo un error: " + e.getMessage());
        }
    }
}
