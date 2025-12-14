package Tema02_Repaso;

import java.io.*;

//8.- Crear un informe con estadísticas de un texto
//Lee texto.txt y genera un archivo informe.txt con:
//
//número de líneas,
//número total de caracteres,
//número total de palabras.
public class Repaso17 {
    public static void main(String[] args) {
        File f = new File("carpeta_ficheros\\texto.txt");
        File nf = new File("carpeta_ficheros\\informe.txt");
        try(BufferedReader br = new BufferedReader(new FileReader(f));
            BufferedWriter bw = new BufferedWriter(new FileWriter(nf))){
            String linea;
            int contCaracter= 0;
            int contPalabra = 0;
            int contLinea = 0;
            while((linea = br.readLine())!= null){
                contLinea++;
                contCaracter = linea.length();
                String [] listaPalabra = linea.trim().split("\\s+");
                contPalabra = listaPalabra.length;
            }
            bw.write("\nTus linea son: " + contLinea + "\nTus palabras son: " + contPalabra + "\nTus caracteres son: " + contCaracter);
            System.out.println("\nTus linea son: " + contLinea + "\nTus palabras son: " + contPalabra + "\nTus caracteres son: " + contCaracter);
        }catch (IOException e){
            System.out.println("Hubo un error: " + e );
        }
    }
}
