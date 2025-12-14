package Tema03_Repaso;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;

public class Ejercicio03 {
    public static void main(String[] args) {
        File f = new File("carpeta_xml\\alumnos.xml");

        try{
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(f);

            doc.getDocumentElement().normalize();

            NodeList nl = doc.getElementsByTagName("alumno");

            System.out.println("Número de alumnos: " + nl.getLength());

            for(int i = 0; i < nl.getLength(); i++ ){
                Node n = nl.item(i);
                Element element = (Element) n;

                float nota = Float.parseFloat(element.getElementsByTagName("nota").item(0).getTextContent());
                if(nota >= 5.0){
                    System.out.println("\nAlumno id: " + element.getAttribute("id"));
                    System.out.println("\nCurso: " + element.getAttribute("curso"));
                    System.out.println("\nNombre: " + element.getElementsByTagName("nombre").item(0).getTextContent());
                    System.out.println("\nNota: " + element.getElementsByTagName("nota").item(0).getTextContent());

                }
                System.out.println("______________________________________________________________________________________________________________________________________________");
            }



        }catch (Exception e){
            System.out.println("Hubo un error" + e);
        }
    }
}
