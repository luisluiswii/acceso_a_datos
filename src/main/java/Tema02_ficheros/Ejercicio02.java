package Tema02_ficheros;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

//2.- Contar las líneas de un archivo
//Lee el archivo texto.txt y muestra cuántas líneas tiene.
public class Ejercicio02    {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Luis-Dev\\Desktop\\2ºaño_general\\2ºCurso_dev\\acceso_a_datos\\src\\main\\java\\Tema02_ficheros\\carpeta_ficheros\\texto.txt");
        var cont = 1;
        if(!f.exists()){
            System.out.println("El archivo no existe");
        }else{
            try(BufferedReader br = new BufferedReader(new FileReader(f))){
                String line;
                while ((line = br.readLine()) != null){
                    System.out.println("Esta es la linea: " + cont +"º "+line);
                    cont++;
                }

            }catch (IOException e){
                System.out.println("El error fue: " + e.getMessage());
            }
        }
    }
}
