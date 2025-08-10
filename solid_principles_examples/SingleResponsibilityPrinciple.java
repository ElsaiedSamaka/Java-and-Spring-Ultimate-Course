package solid_principles_examples;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Single Responsibility Principle Example
 * 
 * This principle states that a class should have only one reason to change,
 * meaning it should have only one responsibility.
 */
public class SingleResponsibilityPrinciple {

    public static void main(String[] args) {
        // Create a journal and add entries
        Journal journal = new Journal();
        journal.addEntry("I woke up early today");
        journal.addEntry("I learned about SOLID principles");

        System.out.println(journal);

        // Use a separate class for persistence concerns
        PersistenceManager persistenceManager = new PersistenceManager();
        String filename = "journal.txt";
        try {
            persistenceManager.saveToFile(journal, filename);
            System.out.println("Journal saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving journal: " + e.getMessage());
        }
    }
}

// Journal class has the single responsibility of managing journal entries
class Journal {
    private final List<String> entries = new ArrayList<>();
    private static int count = 0;

    public void addEntry(String text) {
        entries.add((++count) + ": " + text);
    }

    public void removeEntry(int index) {
        entries.remove(index);
    }

    @Override
    public String toString() {
        return String.join(System.lineSeparator(), entries);
    }
}

// PersistenceManager has the single responsibility of saving objects to files
class PersistenceManager {
    public void saveToFile(Journal journal, String filename) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(journal.toString());
        }
    }

    // Could have more methods related to persistence
    public Journal loadFromFile(String filename) {
        // Implementation for loading a journal from a file
        return new Journal();
    }
}
