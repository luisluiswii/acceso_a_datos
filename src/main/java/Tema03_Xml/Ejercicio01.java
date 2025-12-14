package Tema03_Xml;
/*
1. Leer todos los títulos de un XML sencillo

XML de partida (libros.xml):

<biblioteca>

   <libro>

       <titulo>El Quijote</titulo>

       <autor>Cervantes</autor>

   </libro>

   <libro>

       <titulo>Cien años de soledad</titulo>

       <autor>García Márquez</autor>

   </libro>

</biblioteca>

Tarea:

Cargar el XML usando DOM.
Recorrer todos los elementos <libro>.
Mostrar por consola solo los títulos de los libros.

 */

import java.io.*;

//Librerías de DOM
import org.w3c.dom.*;

//Clases JAXP
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;

public class Ejercicio01 {

    public static void main(String[] args) {

        File file = new File("carpeta_xml\\libros.xml");

        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(file);
            //Se ha construido una estructura DOM en doc

            //Normalización del fichero
            doc.getDocumentElement().normalize();


            // Se almacenan los nodos para luego mostrar la
            // cantidad de ellos con el método0 getLength()

            NodeList nList = doc.getElementsByTagName("libro");

            System.out.println("Número de libro: " + nList.getLength());

            for(int temp = 0; temp < nList.getLength(); temp++) {

                Node nNode = nList.item(temp);

                if(nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;

                    System.out.println("Nombre: " + eElement.getElementsByTagName("titulo").item(0).getTextContent());
                    System.out.println("autor: " + eElement.getElementsByTagName("autor").item(0).getTextContent());

                }
            }


        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}