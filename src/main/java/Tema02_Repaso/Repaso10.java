package Tema02_Repaso;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/*
    8.- Crear un informe con estadísticas de un texto
    Lee texto.txt y genera un archivo informe.txt con:

    número de líneas,
    número total de caracteres,
    número total de palabras.
 */
public class Repaso10 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\informe.txt");
        int contLineas = 0;
        int contCaracteres = 0;
        int contPalabras = 0;
        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            String linea;
            while((linea = br.readLine())!= null){
                contLineas++;
                contCaracteres = contLineas + linea.length();
                String [] listaPalabras = linea.trim().split("\\s+");
                if(!linea.trim().isEmpty()){
                    contPalabras += listaPalabras.length;
                }
            }
        }catch (IOException e){
            System.out.println("HUbo un error: " + e );
        }
        System.out.println("Lineas:"+contLineas+
                            "\nPalabras: " +contPalabras+
                            "\nCaracteres: " + contCaracteres);
    }
}
