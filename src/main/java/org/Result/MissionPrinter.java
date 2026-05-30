package org.Result;


import org.Base.*;

public class MissionPrinter {

    public static void print(Mission mission) {
        if (mission == null) {
            System.out.println("Нет информации о миссии.");
            return;
        }

        System.out.println("\n    MISSION REPORT");

        System.out.println("\nSorcerers");
        if (mission.getSorcerers() == null || mission.getSorcerers().isEmpty()) {
            System.out.println("Нету");
        } else {
            for (Sorcerer s : mission.getSorcerers()) {
                System.out.printf("%s", nullSafe(s.getName()));
                if (s.getRank() != null && !s.getRank().isEmpty())
                    System.out.printf(" (%s)", s.getRank());
                System.out.println();
            }
        }

        System.out.println("\nCurse");
        Curse curse = mission.getCurse();
        if (curse == null) {
            System.out.println("Не указано");
        } else {
            System.out.printf("Name: %s\n", nullSafe(curse.getName()));
            System.out.printf("Threat Level: %s\n", nullSafe(curse.getThreatLevel()));
        }

        System.out.println("\nTechniques");
        if (mission.getTechniques() == null || mission.getTechniques().isEmpty()) {
            System.out.println("Нету");
        } else {
            for (Technique t : mission.getTechniques()) {
                System.out.printf("%s", nullSafe(t.getName()));
                if (t.getType() != null && !t.getType().isEmpty())
                    System.out.printf(" [%s]", t.getType());
                if (t.getOwner() != null && !t.getOwner().isEmpty())
                    System.out.printf(" (owner: %s)", t.getOwner());
                if (t.getDamage() > 0)
                    System.out.printf("damage: %d", t.getDamage());
                System.out.println();
            }
        }

        System.out.println("\nOutcome");
        String outcome = mission.getOutcome();
        if (outcome == null) {
            System.out.println("Не указано");
        } else {
            System.out.printf("Status: %s\n", nullSafe(mission.getOutcome()));
            System.out.println();

        }
    }

    private static String nullSafe(String s) {
        return s == null ? "" : s;
    }
}