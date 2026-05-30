package org.Parsers;

import org.Base.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class TxtMissionParser implements IMissionParser {

    @Override
    public Mission parse(File file) throws IOException {
        Map<String, String> kv = new LinkedHashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                int colon = line.indexOf(':');
                if (colon > 0) {
                    String key = line.substring(0, colon).trim();
                    String value = line.substring(colon + 1).trim();
                    kv.put(key, value);
                }
            }
        }

        Mission mission = new Mission();

        mission.setMissionId(kv.get("missionId"));
        mission.setDate(kv.get("date"));
        mission.setLocation(kv.get("location"));
        mission.setDamageCost(parseInt(kv.get("damageCost"), 0));

        String outcomeStr = kv.get("outcome");
        if (outcomeStr != null) {
            mission.setOutcome(new String(outcomeStr));
        }

        String curseName = kv.get("curse.name");
        String curseThreat = kv.get("curse.threatLevel");
        if (curseName != null || curseThreat != null) {
            Curse curse = new Curse();
            curse.setName(curseName);
            curse.setThreatLevel(curseThreat);
            mission.setCurse(curse);
        }

        Map<Integer, Sorcerer> sorcererMap = new TreeMap<>();
        for (String key : kv.keySet()) {
            if (key.startsWith("sorcerer[") && key.endsWith("].name")) {
                int idx = extractIndex(key);
                if (idx >= 0) {
                    Sorcerer s = sorcererMap.computeIfAbsent(idx, k -> new Sorcerer());
                    s.setName(kv.get(key));
                }
            } else if (key.startsWith("sorcerer[") && key.endsWith("].rank")) {
                int idx = extractIndex(key);
                if (idx >= 0) {
                    Sorcerer s = sorcererMap.computeIfAbsent(idx, k -> new Sorcerer());
                    s.setRank(kv.get(key));
                }
            }
        }
        mission.setSorcerers(new ArrayList<>(sorcererMap.values()));

        Map<Integer, Technique> techniqueMap = new TreeMap<>();
        for (String key : kv.keySet()) {
            if (key.startsWith("technique[") && key.endsWith("].name")) {
                int idx = extractIndex(key);
                if (idx >= 0) {
                    Technique t = techniqueMap.computeIfAbsent(idx, k -> new Technique());
                    t.setName(kv.get(key));
                }
            } else if (key.startsWith("technique[") && key.endsWith("].type")) {
                int idx = extractIndex(key);
                if (idx >= 0) {
                    Technique t = techniqueMap.computeIfAbsent(idx, k -> new Technique());
                    t.setType(kv.get(key));
                }
            } else if (key.startsWith("technique[") && key.endsWith("].owner")) {
                int idx = extractIndex(key);
                if (idx >= 0) {
                    Technique t = techniqueMap.computeIfAbsent(idx, k -> new Technique());
                    t.setOwner(kv.get(key));
                }
            } else if (key.startsWith("technique[") && key.endsWith("].damage")) {
                int idx = extractIndex(key);
                if (idx >= 0) {
                    Technique t = techniqueMap.computeIfAbsent(idx, k -> new Technique());
                    t.setDamage(parseInt(kv.get(key), 0));
                }
            }
        }
        mission.setTechniques(new ArrayList<>(techniqueMap.values()));

        return mission;
    }

    private int extractIndex(String key) {
        int start = key.indexOf('[');
        int end = key.indexOf(']', start);
        if (start >= 0 && end > start) {
            try {
                return Integer.parseInt(key.substring(start + 1, end));
            } catch (NumberFormatException e) {}
        }
        return -1;
    }
    private int parseInt(String value, int defaultValue) {
        if (value == null) return defaultValue;
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}