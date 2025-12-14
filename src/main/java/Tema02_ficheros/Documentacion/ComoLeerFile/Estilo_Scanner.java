package Tema02_ficheros.Documentacion.ComoLeerFile;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/*
    Clase: Scanner
    ----------------------------------------------------------------------------------
    QUÉ ES:
        Clase pensada para leer datos de entrada (teclado, archivos, cadenas).
    CÓMO FUNCIONA:
        Divide el texto en "tokens"(palabras, números, etc.) según delimitadores(por defecto, espacios y saltos de línea).
        Tiene métodos como nextLine(), nextInt(), nextDouble().
    VENTAJAS:
        Fácil de usar e ideal para leer numeros o palabras entre líneas.
    DESVENTAJAS:
        Menos eficiente que el BufferedReader en archivos muy grandes.
 */
public class Estilo_Scanner {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(new File("EjemploArchivo.txt"))){
            while (sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
