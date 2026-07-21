package util;

import java.io.*;
import java.util.logging.Logger;

public class FileUtil {
    private static final Logger LOGGER = Logger.getLogger(FileUtil.class.getName());

    private FileUtil() {}

    public static void serialize(Object obj, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(obj);
        } catch (IOException e) {
            LOGGER.warning("Failed to save data to " + filePath + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T deserialize(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (T) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            LOGGER.warning("Failed to load data from " + filePath + ": " + e.getMessage());
            return null;
        }
    }
}
