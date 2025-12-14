package Tema03_Xml;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.lang.Math;

/*
3. Contar nodos y calcular una media

Usando el mismo "alumnos.xml" del ejercicio 2:

Tarea:

Contar cuántos alumnos hay en total.
Calcular la nota media de todos los alumnos.
Mostrar:
Número total de alumnos.
Nota media con dos decimales.
 */
public class Ejercicio03 {
    public static void main(String[] args) {

        File file = new File("carpeta_xml\\alumnos.xml");
        int contAlumnos = 0;
        float mediaNota = 0;
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(file);
            //Se ha construido una estructura DOM en doc

            //Normalización del fichero
            doc.getDocumentElement().normalize();


            // Se almacenan los nodos para luego mostrar la
            // cantidad de ellos con el método0 getLength()

            NodeList nList = doc.getElementsByTagName("alumno");


            for(int temp = 0; temp < nList.getLength(); temp++) {

                Node nNode = nList.item(temp);

                if(nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    float nota = Float.parseFloat(eElement.getElementsByTagName("nota").item(0).getTextContent());
                    contAlumnos++;
                    mediaNota = mediaNota + nota;
                }
            }
            mediaNota = mediaNota /contAlumnos;
            System.out.println("El total de alumnos es: " + contAlumnos + "\nSu media es de : " + mediaNota);

        } catch(Exception e) {
            e.printStackTrace();
        }

    }
}
