package Tema02_Repaso;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//2.- Contar las líneas de un archivo
//Lee el archivo texto.txt y muestra cuántas líneas tiene.
public class Repaso04 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        try(FileReader fr = new FileReader(f)){
            int c;
            int cont = 0;
            while((c = fr.read())!= -1){
                System.out.println((char) c);
                cont++;
            }
            System.out.println("Leíste " + cont + "lineas");
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }
    }
}
