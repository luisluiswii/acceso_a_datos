package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.FileInputStream;
import java.io.IOException;

/*
    Clase FileInputStream
    --------------------------------------------------------------------------------------------------------------------------------
    ¿QUÉ ES?
    - Clase para leer archivos en bruto, byte a byte. Se utiliza para archivos binarios como imágenes, audio, etc.

    ¿CÓMO FUNCIONA?
    - El método0 read() devuelve un byte (valor entre 0 y 255).
    - Se puede convertir ese byte a carácter si se desea mostrar como texto, aunque no es recomendable para archivos binarios.

    VENTAJAS:
    - Permite leer cualquier tipo de archivo, no solo texto.
    - Útil para procesar datos binarios directamente.

    DESVENTAJAS:
    - Para archivos de texto, se requiere convertir los bytes a caracteres usando codificación adecuada.
    - No tiene métodos como readLine(), por lo que no es ideal para texto plano.
    -------------------------------------------------------------------------------------------------------------------------------
*/

public class Estilo_InputStream {

    public static void main(String[] args) {
        // try-with-resources: asegura el cierre automático del archivo al finalizar
        try (FileInputStream fis = new FileInputStream("C:\\Users\\Luis-Dev\\Pictures\\1fLLco87_400x400.png"))/* En este caso importo un png pero lo ideal para que fuera legible sería un .txt */ {

            int b; // Variable para almacenar cada byte leído

            // Bucle que lee byte a byte hasta el final del archivo (read() devuelve -1 al terminar)
            while ((b = fis.read()) != -1) {
                // Se convierte el byte a carácter y se imprime (solo útil si el archivo es texto)
                System.out.print((char) b);
            }

        } catch (IOException e) {
            System.out.println("Hubo un error: " + e.getMessage());
        }
    }
}
