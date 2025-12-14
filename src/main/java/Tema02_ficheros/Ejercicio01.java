package Tema02_ficheros;

import java.beans.FeatureDescriptor;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

//1.- Leer un archivo de texto línea a línea
//Crea un programa que lea un archivo llamado texto.txt
// y muestre su contenido línea a línea por consola.
public class Ejercicio01 {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\src\\main\\java\\Tema02_ficheros\\carpeta_ficheros\\texto.txt");
     if(!f.exists()){
         System.out.println("El archivo no existe");
     }else{
         try(BufferedReader br = new BufferedReader(new FileReader(f))){
             String line;
             while ((line = br.readLine()) != null){
                 System.out.println(line);
             }

         }catch (IOException e){
             System.out.println("El error fue: " + e.getMessage());
         }
     }
    }
}
