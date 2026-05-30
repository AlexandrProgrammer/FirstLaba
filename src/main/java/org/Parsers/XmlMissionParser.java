package org.Parsers;

import org.Base.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class XmlMissionParser implements IMissionParser {

    @Override
    public Mission parse(File file) throws IOException {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            doc.getDocumentElement().normalize();

            Mission mission = new Mission();

            mission.setMissionId(getElementText(doc, "missionId"));
            mission.setDate(getElementText(doc, "date"));
            mission.setLocation(getElementText(doc, "location"));
            mission.setDamageCost(getElementInt(doc, "damageCost", 0));

            String outcomeStr = getElementText(doc, "outcome");
            if (outcomeStr != null) {
                mission.setOutcome(new String(outcomeStr));
            }

            Element curseElem = (Element) doc.getElementsByTagName("curse").item(0);
            if (curseElem != null) {
                Curse curse = new Curse();
                curse.setName(getElementText(curseElem, "name"));
                curse.setThreatLevel(getElementText(curseElem, "threatLevel"));
                mission.setCurse(curse);
            }

            NodeList sorcererNodes = doc.getElementsByTagName("sorcerer");
            List<Sorcerer> sorcerers = new ArrayList<>();
            for (int i = 0; i < sorcererNodes.getLength(); i++) {
                Element elem = (Element) sorcererNodes.item(i);
                Sorcerer s = new Sorcerer();
                s.setName(getElementText(elem, "name"));
                s.setRank(getElementText(elem, "rank"));
                if (s.getName() != null) sorcerers.add(s);
            }
            mission.setSorcerers(sorcerers);

            NodeList techniqueNodes = doc.getElementsByTagName("technique");
            List<Technique> techniques = new ArrayList<>();
            for (int i = 0; i < techniqueNodes.getLength(); i++) {
                Element elem = (Element) techniqueNodes.item(i);
                Technique t = new Technique();
                t.setName(getElementText(elem, "name"));
                t.setType(getElementText(elem, "type"));
                t.setOwner(getElementText(elem, "owner"));
                mission.setDamageCost(getElementInt(doc, "damageCost", 0));
                if (t.getName() != null) techniques.add(t);
            }
            mission.setTechniques(techniques);

            return mission;
        } catch (Exception e) {
            throw new IOException("Не получилось запарсить файл XML", e);
        }
    }

    private String getElementText(Document doc, String tagName) {
        NodeList nodes = doc.getElementsByTagName(tagName);
        if (nodes.getLength() > 0) {
            return nodes.item(0).getTextContent().trim();
        }
        return null;
    }

    private String getElementText(Element parent, String tagName) {
        NodeList nodes = parent.getElementsByTagName(tagName);
        if (nodes.getLength() > 0) {
            return nodes.item(0).getTextContent().trim();
        }
        return null;
    }

    private int getElementInt(Document doc, String tagName, int defaultValue) {
        NodeList nodes = doc.getElementsByTagName(tagName);
        if (nodes.getLength() > 0) {
            try {
                return Integer.parseInt(nodes.item(0).getTextContent().trim());
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
}