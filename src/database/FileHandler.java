package database;

import utils.Constants;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles file I/O operations for data persistence
 */
public class FileHandler {
    
    static {
        try {
            Files.createDirectories(Paths.get(Constants.DATA_DIRECTORY));
        } catch (IOException e) {
            System.err.println("Error creating data directory: " + e.getMessage());
        }
    }
    
    /**
     * Save objects to file using serialization
     */
    public static <T> void saveToFile(List<T> objects, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(filename))) {
            oos.writeObject(objects);
        }
    }
    
    /**
     * Load objects from file using deserialization
     */
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadFromFile(String filename) throws IOException, ClassNotFoundException {
        File file = new File(filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        }
    }
}