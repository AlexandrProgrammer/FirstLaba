package org.Result;

import org.Base.Mission;
import org.Logger.MissionsLogger;
import org.Parsers.IMissionParser;
import org.Parsers.JsonMissionParser;
import org.Parsers.TxtMissionParser;
import org.Parsers.XmlMissionParser;

import java.io.File;
import java.util.Scanner;

public class ConsoleUI {

    private final MissionsLogger logger = new MissionsLogger();

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Свиток структуры проклятых данных");
        System.out.println("Введите путь к файлу / 'info' для просмотра лога / 'exit' для выхода.");

        while (true) {
            System.out.print("\n> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Завершение работы");
                break;
            }

            if (input.equalsIgnoreCase("info")) {
                System.out.print(logger.getLogSummary());
                continue;
            }

            if (!input.isEmpty()) {
                processFile(input);
            } else {
                System.out.println("Введите путь к файлу, 'info' или 'exit'.");
            }
        }
    }

    private void processFile(String path) {
        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            System.err.println("Ошибка: файл не найден или некорректный путь.");
            return;
        }


        try {
            IMissionParser parser = getParserForFile(file);
            Mission mission = parser.parse(file);
            MissionPrinter.print(mission);
            logger.writeLog(mission);
        } catch (Exception e) {
            System.err.println("Ошибка при разборе файла: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private IMissionParser getParserForFile(File file) throws Exception {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".json")) {
            return new JsonMissionParser();
        } else if (name.endsWith(".xml")) {
            return new XmlMissionParser();
        } else if (name.endsWith(".txt")) {
            return new TxtMissionParser();
        } else {
            throw new Exception("Ошибка: неподдерживаемый формат файла. Используйте .json, .xml или .txt");
        }
    }
}