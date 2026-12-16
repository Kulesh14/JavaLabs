import org.xml.sax.*;
import org.xml.sax.helpers.*;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.*;


public class XMLHandler extends DefaultHandler {
    private boolean flagSur = false;
    private boolean flagSub = false;
    private boolean flagMark = false;
    private Result tempRes;
    private AbstractList<Result> list;

    XMLHandler(AbstractList<Result> list){
        this.list = list;
        tempRes = new Result();
    }

    public void startElement(String namespaceUri,
                             String localName,
                             String qualifiedName,
                             Attributes attributes)
            throws SAXException, NumberFormatException {
        if (qualifiedName.equals("students")) {
            list.clear();
        } else if (qualifiedName.equals("student")) {
            tempRes = new Result();
            int idishnik = Integer.parseInt(attributes.getValue("id"));
            tempRes.setCardID(idishnik);
        } else if (qualifiedName.equals("surname")) {
            flagSur = true;
        }
        else if (qualifiedName.equals("subject")) {
            flagSub = true;
        }
        else if (qualifiedName.equals("mark")) {
            flagMark = true;
        }
    }


    public void endElement(String namespaceUri,
                           String localName,
                           String qualifiedName)
            throws SAXException {
        if (qualifiedName.equals("student")) {
            list.add(tempRes);
        } else if (qualifiedName.equals("surname")) {
            flagSur = false;
        } else if (qualifiedName.equals("subject")) {
            flagSub = false;
        } else if (qualifiedName.equals("mark")) {
            flagMark = false;
        }
    }

    public void characters(char[] chars,
                           int startIndex,
                           int length)
            throws NumberFormatException {
        if (flagSur || flagSub || flagMark) {
            String dataString = new String(chars, startIndex, length).trim();
            if (flagMark) {
                 tempRes.setMark(Integer.parseInt(dataString));
            } else if (flagSub) {
                tempRes.setSubject(dataString);
            } else if (flagSur) {
                tempRes.setSurname(dataString);
            }
        }
    }

    public void endDocument() throws SAXException {
        tempRes = new Result();
    }
}