package Tema03_Repaso;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;

public class Ejercicio01 {
    public static void main(String[] args) {
        File file  = new File("carpeta_xml\\libros.xml");
        try{
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(file);

            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName("libro");

            System.out.println("Número de libro: " + nodeList.getLength());

            for( int i = 0; i < nodeList.getLength();i++){

                Node nNode = nodeList.item(i);

                if(nNode.getNodeType() == Node.ELEMENT_NODE){
                    Element element = (Element)  nNode;
                    System.out.println("Nombre: " + element.getElementsByTagName("titulo").item(0).getTextContent());
                    System.out.println("Autor: " + element.getElementsByTagName("autor").item(0).getTextContent());
                }

            }


        }catch (Exception e){
            System.out.println("Hubo un error " + e );
        }
    }
}
