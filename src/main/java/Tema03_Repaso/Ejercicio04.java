package Tema03_Repaso;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class Ejercicio04 {
    public static void main(String[] args) {
        try{
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.newDocument();

            Element er = doc.createElement("Empresa");
            doc.appendChild(er);
            Element departamento = doc.createElement("Departamento");
            er.appendChild(departamento);
            Attr attr = doc.createAttribute("nombre");
            attr.setValue("Informática");
            departamento.setAttributeNode(attr);
            Element empleado = doc.createElement("empleado");
            departamento.appendChild(empleado);
            Element nombre = doc.createElement("nombre");
            nombre.setTextContent("Ana");
            empleado.appendChild(nombre);
            Element puesto = doc.createElement("puesto");
            puesto.setTextContent("Desarrolladora");
            empleado.appendChild(puesto);

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("carpeta_xml\\empresa.xml"));

            transformer.transform(source, result);

            System.out.println("Fin de programa -> Se a creado del fichero XML");

        }catch (Exception e){
            System.out.println("Hubo un error: " + e);
        }
    }
}
