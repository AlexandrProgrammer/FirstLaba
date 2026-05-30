package org.Parsers;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.Base.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonMissionParser implements IMissionParser {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public Mission parse(File file) throws IOException {
        JsonNode root = mapper.readTree(file);
        Mission mission = new Mission();

        mission.setMissionId(getText(root, "missionId"));
        mission.setDate(getText(root, "date"));
        mission.setLocation(getText(root, "location"));
        mission.setDamageCost(root.has("damageCost") ? root.get("damageCost").asInt() : 0);
        String outcomeStr = getText(root, "outcome");
        if (outcomeStr != null) {
            mission.setOutcome(new String(outcomeStr));
        }

        JsonNode curseNode = root.get("curse");
        if (curseNode != null) {
            Curse curse = new Curse();
            curse.setName(getText(curseNode, "name"));
            curse.setThreatLevel(getText(curseNode, "threatLevel"));
            mission.setCurse(curse);
        }

        JsonNode sorcerersNode = root.get("sorcerers");
        if (sorcerersNode != null && sorcerersNode.isArray()) {
            List<Sorcerer> sorcerers = new ArrayList<>();
            for (JsonNode node : sorcerersNode) {
                Sorcerer s = new Sorcerer();
                s.setName(getText(node, "name"));
                s.setRank(getText(node, "rank"));
                if (s.getName() != null) sorcerers.add(s);
            }
            mission.setSorcerers(sorcerers);
        }

        JsonNode techniquesNode = root.get("techniques");
        if (techniquesNode != null && techniquesNode.isArray()) {
            List<Technique> techniques = new ArrayList<>();
            for (JsonNode node : techniquesNode) {
                Technique t = new Technique();
                t.setName(getText(node, "name"));
                t.setType(getText(node, "type"));
                t.setOwner(getText(node, "owner"));
                mission.setDamageCost(root.has("damageCost") ? root.get("damageCost").asInt() : 0);                if (t.getName() != null) techniques.add(t);
            }
            mission.setTechniques(techniques);
        }

        return mission;
    }

    private String getText(JsonNode node, String fieldName) {
        JsonNode f = node.get(fieldName);
        return (f != null && f.isTextual()) ? f.asText() : null;
    }
}