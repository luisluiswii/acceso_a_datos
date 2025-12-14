package Tema02_ficheros;

import java.io.*;
import java.util.Scanner;

//8.- Crear un informe con estadísticas de un texto
//Lee texto.txt y genera un archivo informe.txt con:
//
//número de líneas,
//número total de caracteres,
//número total de palabras.
public class Ejercicio08 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        File nf = new File("carpeta_ficheros\\informe.txt");

        int contLinea = 0;
        int contPalabra= 0;
        int contChar= 0;

        try(BufferedReader br = new BufferedReader(new FileReader(f));
            BufferedWriter bw = new BufferedWriter(new FileWriter(nf))){

            String linea;
            while((linea =br.readLine())!=null){
                contLinea++;
                contChar += linea.length();
                String[] arrayPalabras = linea.trim().split("\\s+");
                if(!linea.trim().isEmpty()){
                    contPalabra += arrayPalabras.length;
                }
            }
            bw.write("Numero de lineas: " + contLinea +
                        "\nNumero de palabras: " + contPalabra +
                        "\nNumero de char: " + contChar);
            System.out.println("Informe guardado correctamente");
        }catch (IOException iOe){
            System.out.println("Hubo un error" + iOe.getMessage());
        }


    }
}
