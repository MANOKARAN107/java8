package com.xml;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.FileInputStream;

/**
 * XMLParsingExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.xml
 * @created Feb 28, 2025
 */
public class XMLParsingExample {

    public static void main(String[] args) throws Exception {
        File file = new File("Student.xml");
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);
        documentBuilderFactory.setXIncludeAware(true);
        DocumentBuilder builder = documentBuilderFactory.newDocumentBuilder();
        FileInputStream fstream = new FileInputStream(file);
        InputSource inputSource = new InputSource(fstream);
        inputSource.setSystemId(file.toURI().toASCIIString());
        Document doc = builder.parse(inputSource);

        if(fstream != null)
            fstream.close();


        Element documentElement = doc.getDocumentElement();
        String name = documentElement.getAttribute("name");

        NodeList childNodes = documentElement.getChildNodes();

        for (int i = 0; i < childNodes.getLength(); i++) {
            Node item = childNodes.item(i);
            if (item.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) item;
                String nodeValue = element.getTextContent();
                System.out.println(nodeValue);
            }
        }
        System.out.println(name);
    }
}
