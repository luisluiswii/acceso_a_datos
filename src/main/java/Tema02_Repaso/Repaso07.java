package Tema02_Repaso;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/*
    5.- Añadir texto al final de un archivo existente
    Pide al usuario un texto y añádelo al final del archivo log.txt sin borrar lo anterior. (modo append)
 */
public class Repaso07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File f = new File("carpeta_ficheros\\log.txt");
        try(BufferedWriter bw = new BufferedWriter( new FileWriter(f, true))){
            System.out.println("Que texto quieres poner al final?: ");
            String anyadido = sc.nextLine();
            bw.write(anyadido);
            bw.newLine();
            System.out.println("Texto añadido correctamente a log.txt");
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }
    }
}
