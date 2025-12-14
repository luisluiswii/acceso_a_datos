/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
public class E7_FiltrarPorPalabra {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);
             BufferedReader br = new BufferedReader(new FileReader("texto.txt"))) {
            System.out.print("Palabra a buscar: ");
            String palabra = sc.nextLine().toLowerCase(Locale.ROOT);
            String linea;
            boolean alguna = false;
            int cont=0;
            while ((linea = br.readLine()) != null) {
                cont++;
                if (linea.toLowerCase(Locale.ROOT).contains(palabra)) {
                    /* imprimir en UTF8*/
                    System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
                    System.out.println("La palabra está en la linea "+cont+". Este es el contenido de dicha linea: '"+linea+"'");
                    alguna = true;
                }
            }
            if (!alguna) System.out.println("No se encontraron líneas con " + palabra);
        } catch (IOException e) {
            System.out.println("Error leyendo texto.txt: " + e.getMessage());
        }
    }
}

/*
Locale.ROOT representa una configuración regional neutral,
es decir, sin asociar un idioma o país específico.

En Java, cuando haces toLowerCase() o toUpperCase() sin especificar un Locale,
el comportamiento depende del idioma del sistema.
Esto puede causar errores en ciertos idiomas.
*/