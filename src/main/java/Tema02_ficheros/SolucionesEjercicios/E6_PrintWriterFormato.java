/*
 * José Manuel Ruiz
 * Ilerna
 */

package Tema02_ficheros.SolucionesEjercicios;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
public class E6_PrintWriterFormato {
    public static void main(String[] args) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("datos.txt"))) {
            pw.printf("Nombre: %s - Edad: %d%n", "Ana", 22);
            pw.printf("Nombre: %s - Edad: %d%n", "Luis", 25);
            pw.printf("Nombre: %s - Edad: %d%n", "Marta", 20);
            System.out.println("Generado datos.txt con formato.");
        } catch (IOException e) {
            System.out.println("Error creando datos.txt: " + e.getMessage());
        }
    }
}

/*
Especificador	Tipo de dato esperado	Ejemplo	Resultado
%s	Cadena (String)	System.out.printf("Hola %s", "Ana");	Hola Ana
%d	Entero (int, long, short, byte)	System.out.printf("%d", 25);	25
%f	Número decimal (float, double)	System.out.printf("%.2f", 3.1416);	3.14
%c	Carácter (char)	System.out.printf("%c", 'A');	A
%b	Booleano (boolean)	System.out.printf("%b", true);	true
%n	Salto de línea (dependiente del SO)	System.out.printf("Línea 1%nLínea 2");	Línea 1 
Línea 2
%%	Símbolo de porcentaje literal	System.out.printf("Descuento: 10%%");	Descuento: 10%
*/
