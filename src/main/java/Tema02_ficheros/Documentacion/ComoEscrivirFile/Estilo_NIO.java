package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/*
    Clase: Files.write() (Java NIO)
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Método0 de la clase Files (Java NIO) que permite escribir directamente en archivos.
    - Pertenece al paquete java.nio.file → más moderno que java.io.

    ¿CÓMO FUNCIONA?
    - Se usa Files.write() pasando la ruta del archivo y el contenido como lista de líneas o array de bytes.
    - Puede sobrescribir o crear el archivo automáticamente.
    - También permite opciones como APPEND para añadir contenido.

    VENTAJAS:
    - Muy conciso y moderno.
    - Ideal para escribir listas de líneas o contenido completo de golpe.
    - No requiere cerrar recursos manualmente.

    DESVENTAJAS:
    - No tan flexible para escritura línea por línea en bucles.
    - Menos control sobre el flujo si se necesita escritura progresiva.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_NIO {
    public static void main(String[] args) {
        // Ruta del archivo usando Path (Java NIO)
        Path ruta = Path.of("archivo5.txt");

        // Lista de líneas que queremos escribir
        List<String> contenido = List.of(
                "Hola Jose",
                "Esto es Files.write() con Java NIO"
        );

        try {
            // Escribe todas las líneas en el archivo (sobrescribe si ya existe)
            Files.write(ruta, contenido);

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
