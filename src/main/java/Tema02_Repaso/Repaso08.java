package Tema02_Repaso;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

//6.- Escribir un archivo con formato usando PrintWriter
//Crea un archivo datos.txt y escribe varias líneas con el siguiente formato:
//
//
//Nombre: Ana - Edad: 22
//Nombre: Luis - Edad: 25
//Nombre: Marta - Edad: 20
//
public class Repaso08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File f = new File("carpeta_ficheros\\datos.txt");
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(f))){
            System.out.println("Introdue el nombre del trajador: ");
            while (true){
                System.out.println("nombre: ");
                String nombre = sc.nextLine().trim();

                if(nombre.equalsIgnoreCase("fin")){
                    break;
                }
                System.out.println("Edad: ");
                String edad = sc.nextLine().trim();
                bw.write("Nombre: " + nombre +" -Edad: " + edad);
                bw.newLine();
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }

    }
}
