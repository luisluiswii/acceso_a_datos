package Tema03_Repaso;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class Ejercicio02 {
    public static void main(String[] args) {

        File file = new File("carpeta_xml\\alumnos.xml");

        try{
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(file);

            doc.getDocumentElement().normalize();

            NodeList nl = doc.getElementsByTagName("alumno");

            System.out.println("Número de alumnos: " + nl.getLength());

            for(int i = 0; i < nl.getLength();i++){

                Node node = nl.item(i);

                Element element = (Element) node;

                float nota = Float.parseFloat(element.getElementsByTagName("nota").item(0).getTextContent());
                if(nota >= 5.0){
                    System.out.println("\nAlumno id: " + element.getAttribute("id"));
                    System.out.println("\nCurso: " + element.getAttribute("curso"));
                    System.out.println("\n Nombre: " + element.getElementsByTagName("nombre").item(0).getTextContent());
                    System.out.println("\n Nota: " + element.getElementsByTagName("nota").item(0).getTextContent());
                }

                System.out.println("--------------------------------------------------------------------");

            }

            System.out.println();
        }catch (Exception e) {
            System.out.println("Hubo un error" + e);
        }



    }
}
