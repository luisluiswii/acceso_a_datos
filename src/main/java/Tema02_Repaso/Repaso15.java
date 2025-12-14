package Tema02_Repaso;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


/*
    2.- Contar las líneas de un archivo
    Lee el archivo texto.txt y muestra cuántas líneas tiene.
 */
public class Repaso15 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        var cont = 1;

        try(BufferedReader br = new BufferedReader(new FileReader(f))){
            String linea;
            while((linea = br.readLine()) != null){
                System.out.println(cont + "º linea: " + linea);
                cont++;

            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
