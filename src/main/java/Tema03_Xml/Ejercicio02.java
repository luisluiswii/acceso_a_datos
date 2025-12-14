package Tema03_Xml;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

/*
2. Leer atributos y filtrar por condición

XML de partida (alumnos.xml):

<clase>

   <alumno id="1" curso="1DAM">

       <nombre>Ana</nombre>

       <nota>8.5</nota>

   </alumno>

   <alumno id="2" curso="1DAM">

       <nombre>Luis</nombre>

       <nota>4.7</nota>

   </alumno>

   <alumno id="3" curso="2DAM">

       <nombre>Marta</nombre>

       <nota>9.1</nota>

   </alumno>

</clase>

Tarea:

Leer todos los alumnos.
Mostrar por consola: id, nombre, curso y nota.
Solo mostrar los alumnos cuya nota sea mayor o igual que 5.
 */
public class Ejercicio02 {
    public static void main(String[] args) {

        File file = new File("carpeta_xml\\alumnos.xml");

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

            System.out.println("Número de alumno: " + nList.getLength());

            for(int temp = 0; temp < nList.getLength(); temp++) {

                Node nNode = nList.item(temp);

                if(nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    float nota = Float.parseFloat(eElement.getElementsByTagName("nota").item(0).getTextContent());
                    if (nota >= 5.0){
                        System.out.println("\nAlumno id: " + eElement.getAttribute("id"));
                        System.out.println("\nCurso: " + eElement.getAttribute("curso"));
                        System.out.println("Nombre: " + eElement.getElementsByTagName("nombre").item(0).getTextContent());
                        System.out.println("Nota: " + eElement.getElementsByTagName("nota").item(0).getTextContent());
                    }

                    System.out.println("___________________________________________________________________________________");
                }
            }


        } catch(Exception e) {
            e.printStackTrace();
        }

    }
}
