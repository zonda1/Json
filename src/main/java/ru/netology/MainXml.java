package ru.netology;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;


import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainXml {
    static void main() throws ParserConfigurationException, IOException, SAXException {

        List<Employee> list = parseXML("data.xml");
        String json = Utils.listToJson(list);
        Utils.writeString(json, "new_data2.json");
    }

    private static List<Employee> parseXML(String s) throws ParserConfigurationException, IOException, SAXException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(s));

        Node root = doc.getDocumentElement();
        System.out.println("Корневой элемент: " + root.getNodeName());
        return read(root);
    }

    private static List<Employee> read(Node root) throws ClassCastException {
        NodeList nodeList = root.getChildNodes();
        List<Employee> staff = new ArrayList<>();
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node_ = nodeList.item(i);
            if (Node.ELEMENT_NODE == node_.getNodeType()) {
                String nodeName = node_.getNodeName();
                System.out.println("Текущий узел: " + nodeName);
                if ("employee".equals(nodeName)) {
                    String[] data = node_.getTextContent().trim().split("\\s+");
                    staff.add(new Employee(Long.parseLong(data[0]), data[1], data[2], data[3], Integer.parseInt(data[4])));
                }

//                System.out.println("Значение текущего узла: " + node_.getTextContent());

                read(node_);
            }
        }
        return staff;
    }

}
