package Tema02_Repaso;

import java.io.*;

/*
    3.- Copiar el contenido de un archivo a otro
    Crea un programa que copie el contenido de origen.txt a copia.txt.

    Si el archivo de destino no existe, debe crearlo.
 */
public class Repaso05 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\origen.txt");
        File nf = new File("carpeta_ficheros\\copia.txt");
        try{
            if(!nf.exists()){
                System.out.println("Debido a que copia.txt no existe vamos a crearla");
                boolean creado = nf.createNewFile();
                if(!creado){
                    System.out.println("no se pudo crear el archivo exitosamente por ende el programa acabara");
                }else{
                    System.out.println("El archivo se creo exitosamente");
                }
            }else{
                System.out.println("Como existe seguiremos con el programa");
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(nf))
            ;BufferedReader br = new BufferedReader(new FileReader(f))){
            String linea;
            while((linea = br.readLine()) != null){
                bw.write(linea);
                bw.append(System.lineSeparator());
            }
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }

    }
}
