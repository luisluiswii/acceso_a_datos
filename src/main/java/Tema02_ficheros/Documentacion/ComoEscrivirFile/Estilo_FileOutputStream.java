package Tema02_ficheros.Documentacion.ComoEscrivirFile;

import java.io.FileOutputStream;
import java.io.IOException;

/*
    Clase: FileOutputStream
    ------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase que permite escribir datos binarios en un archivo.
    - Es útil para guardar imágenes, sonidos, archivos comprimidos, etc.

    ¿CÓMO FUNCIONA?
    - Se crea un objeto FileOutputStream con la ruta del archivo.
    - Se usa el método0 write() para escribir bytes.
    - Se recomienda cerrar con try-with-resources para liberar recursos.

    VENTAJAS:
    - Permite escribir cualquier tipo de dato en formato binario.
    - Ideal para archivos no textuales (imágenes, audio, etc.).

    DESVENTAJAS:
    - No es amigable para escribir texto directamente.
    - Requiere conversión manual de datos a bytes.
    ------------------------------------------------------------------------------------------------------------
*/

public class Estilo_FileOutputStream {
    public static void main(String[] args) {
        // try-with-resources: asegura que el archivo se cierre automáticamente al finalizar
        try (FileOutputStream fos = new FileOutputStream("archivo4.bin")) {

            // Texto que queremos guardar como binario
            String mensaje = "Hola Jose, esto es FileOutputStream";

            // Convertimos el texto a bytes
            byte[] datos = mensaje.getBytes();

            // Escribimos los bytes en el archivo
            fos.write(datos);

        } catch (IOException e) {
            // Captura y muestra cualquier error de entrada/salida
            System.out.println("Error: " + e.getMessage());
        }
    }
}
