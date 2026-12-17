package ru.sfedu.autoservice.config;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class XmlConfig {
    private XmlConfig() {
    }

    public static AppConfig load(Path path) {
        try {
            var document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(path.toFile());
            Map<String, String> values = new HashMap<>();
            NodeList lists = document.getElementsByTagName("list");
            for (int i = 0; i < lists.getLength(); i++) {
                Element list = (Element) lists.item(i);
                List<String> items = new ArrayList<>();
                NodeList children = list.getElementsByTagName("item");
                for (int j = 0; j < children.getLength(); j++) {
                    items.add(children.item(j).getTextContent().trim());
                }
                values.put(list.getAttribute("key"), String.join(",", items));
            }
            NodeList maps = document.getElementsByTagName("map");
            for (int i = 0; i < maps.getLength(); i++) {
                Element map = (Element) maps.item(i);
                NodeList children = map.getElementsByTagName("entry");
                for (int j = 0; j < children.getLength(); j++) {
                    Element entry = (Element) children.item(j);
                    values.put(map.getAttribute("key") + "." + entry.getAttribute("key"), entry.getTextContent().trim());
                }
            }
            return new AppConfig(values);
        } catch (Exception ex) {
            throw new IllegalArgumentException("Не удалось прочитать xml: " + path, ex);
        }
    }
}
