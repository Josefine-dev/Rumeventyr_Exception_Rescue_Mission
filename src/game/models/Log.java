package game.models;

import java.util.ArrayList;

public class Log {
    //Opretter arrayList
    private ArrayList<String> logEntries = new ArrayList<>();

    //Metode der tilføjer ting til loggen
    public void addLogEntry(String logEntry) {
        logEntries.add(logEntry);
    }

    //Printer loggen
    public void printLog() {
        System.out.println("\n-----------------------------------");
        System.out.println("EVENT LOG: ");
        for (String logEntry : logEntries) {
            System.out.println("- " + logEntry);
        }
        System.out.println("-----------------------------------");
    }
}
