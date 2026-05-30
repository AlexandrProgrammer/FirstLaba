package org.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import org.Base.Mission;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MissionsLogger {
    private final String logs = "logs.json";
    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File(logs);

    public void writeLog(Mission mission) {
        try {
            List<Mission> missions = getLogs();
            missions.add(mission);
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, missions);
            System.out.println("Миссия " + mission.getMissionId() + " сохранена в лог.\n");
        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл логов!");
            e.printStackTrace();
        }
    }

    public List<Mission> getLogs() {
        if (!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }
        try {
            CollectionType listType = mapper.getTypeFactory().constructCollectionType(ArrayList.class, Mission.class);
            return mapper.readValue(file, listType);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла логов!");
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public String getLogSummary() {
        List<Mission> missions = getLogs();
        if (missions.isEmpty()) {
            return "Лог пуст. Ещё не было обработано ни одной миссии.\n";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Сохранённые миссии (").append(missions.size()).append(") ---\n");
        for (int i = 0; i < missions.size(); i++) {
            Mission m = missions.get(i);
            sb.append(String.format("%d. ID: %s | Date: %s | Location: %s\n",
                    i + 1,
                    m.getMissionId() != null ? m.getMissionId() : "неизвестно",
                    m.getDate() != null ? m.getDate() : "неизвестно",
                    m.getLocation() != null ? m.getLocation() : "неизвестно"));
        }
        return sb.toString();
    }
}