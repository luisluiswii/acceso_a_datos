package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.FileReader;
import java.io.IOException;



/*
    Clase: FileReader
    --------------------------------------------------------------------------
    ¿QUÉ ES?
    - Es una clase básica para leer archivos de texto en Java.
    - Lee carácter por carácter, devolviendo el código ASCII.

    ¿CÓMO FUNCIONA?
    - El método0 read() devuelve un entero con el código del carácter.
    - Se convierte a char para mostrarlo.

    VENTAJAS:
    - Fácil de usar.
    - Ideal para procesar texto carácter por carácter.

    DESVENTAJAS:
    - No tiene readLine().
    - Poco eficiente para archivos grandes.
    --------------------------------------------------------------------------
*/

/*
@author Nombre Apellido1 Apellido2
@version
 */
public class Estilo_file_reader {
    public static void main(String[] args) {
        try(FileReader fr = new FileReader("EjemploArchivo.txt"))/*Aquí dentro de la function try emcapsulamos al file reader  */{
            int c;//Creamos una variable c (char)
            while((c=fr.read()) !=-1){//la usamos como memoria y referencia para iterar el archivo tantas veces como chars tenga en su interior
                System.out.println((char)c);
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
