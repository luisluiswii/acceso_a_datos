package Tema02_Repaso;

import java.io.*;
import java.util.Scanner;

/*
9.- Reemplazar palabras en un archivo
    Crea un programa que lea texto.txt, reemplace todas
    las apariciones de una palabra (por ejemplo, “error” por “acierto”)
    y guarde el resultado en resultado.txt.
 */
public class Repaso16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la palabra que quieras sustituir: ");
        String palabra = sc.nextLine();
        System.out.println("Dime la palabra para reemplazarla: ");
        String cambio = sc.nextLine();
        File f = new File("carpeta_ficheros\\texto.txt");
        File nf = new File("carpeta_ficheros\\texto.txt");
        try(BufferedReader br = new BufferedReader(new FileReader(f));
            BufferedWriter bw = new BufferedWriter(new FileWriter(nf))){
            String linea;
            while((linea = br.readLine()) != null ){
                String nuevaLinea = linea.replaceAll("\\b" + palabra + "\\s", cambio);
                bw.write(nuevaLinea);
                bw.newLine();
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
