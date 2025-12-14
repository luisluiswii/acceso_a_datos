package Tema02_Repaso;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

//1.- Leer un archivo de texto línea a línea
//Crea un programa que lea un archivo llamado texto.txt
// y muestre su contenido línea a línea por consola.
public class Repaso02 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        try(Scanner sc = new Scanner(f)){
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
