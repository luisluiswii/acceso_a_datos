package Tema02_Repaso;

import java.io.*;

/*
    3.- Copiar el contenido de un archivo a otro
    Crea un programa que copie el contenido de origen.txt a copia.txt.

    Si el archivo de destino no existe, debe crearlo.
 */
public class Repaso14 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\origen.txt");
        File nf = new File("carpeta_ficheros\\destino.txt");
        try(BufferedReader br = new BufferedReader(new FileReader(f));
            BufferedWriter bw = new BufferedWriter(new FileWriter(nf))){
            String linea;
            while((linea = br.readLine())!= null){
                bw.write(linea );
                bw.newLine();
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }
    }
}
