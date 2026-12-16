import javax.xml.parsers.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.tree.*;
import java.io.*;
import java.util.AbstractList;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

import javax.xml.parsers.*;

public class DOMReader {

    public static void readDOM(String filename, AbstractList<Result> list) throws NumberFormatException {
        try {
            DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = builderFactory.newDocumentBuilder();
            Document document = builder.parse(new FileInputStream(new File(filename)));
            document.getDocumentElement().normalize();
            Element rootElement = document.getDocumentElement();
            list.clear();

            NodeList childElements = rootElement.getChildNodes();
            for(int i = 0; i < childElements.getLength(); i++) {
                //System.out.println(i);
                Node childElement = childElements.item(i);
                //System.out.println(childElement.getNodeValue());
                if (childElement.getNodeType() != Node.ELEMENT_NODE) {
                    continue;
                }

                if (!childElement.getNodeName().equals("student"))
                    throw new NumberFormatException();
                //System.out.println(i);
                Result tempRes = new Result();
                NamedNodeMap elementAttributes = childElement.getAttributes();
                if(elementAttributes.getLength() == 1 && elementAttributes.item(0).getNodeName().equals("id")){
                    tempRes.setCardID(Integer.parseInt(elementAttributes.item(0).getNodeValue()));
                }

                NodeList SSMElements = childElement.getChildNodes();
                boolean f1, f2, f3;
                f1 = false;
                f2 = false;
                f3 = false;
                for(int j = 0; j < SSMElements.getLength(); j++) {
                    if (childElement.getNodeType() != Node.ELEMENT_NODE) {
                        continue;
                    }

                    if(SSMElements.item(j).getNodeName().equals("surname")) {
                        tempRes.setSurname(SSMElements.item(j).getTextContent());
                        f1 = true;
                    } else if (SSMElements.item(j).getNodeName().equals("subject")) {
                        tempRes.setSubject(SSMElements.item(j).getTextContent());
                        f2 = true;
                    } else if (SSMElements.item(j).getNodeName().equals("mark")) {
                        tempRes.setMark(Integer.parseInt(SSMElements.item(j).getTextContent()));
                        f3 = true;
                    }
                }

                if(f1 && f2 && f3)
                    list.add(tempRes);
                else
                    throw new NumberFormatException();
            }

        } catch(NumberFormatException | ParserConfigurationException | IOException | SAXException e) {
            throw new NumberFormatException("Проблема с чтением XML файла");
        }
    }
}
