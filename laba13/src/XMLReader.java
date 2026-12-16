import javax.xml.parsers.*;
import org.xml.sax.*;
import org.xml.sax.helpers.*;

import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;

public class XMLReader {

    public static void readXML(String filename, AbstractList<Result> list) throws NumberFormatException{
        DefaultHandler handler = new XMLHandler(list);
        SAXParserFactory factory = SAXParserFactory.newInstance();
        try {
            SAXParser parser = factory.newSAXParser();
            parser.parse(filename, handler);
        } catch(SAXException | NumberFormatException | ParserConfigurationException | IOException e) {
            throw new NumberFormatException("Проблема с чтением XML файла");
        }
    }
}
