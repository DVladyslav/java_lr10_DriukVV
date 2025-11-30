package task2_3.t_lr5;

import org.apache.log4j.Logger;
import java.io.*;

public class FileHandler {
    private static final Logger logger = Logger.getLogger(FileHandler.class);

    public void saveObject(Object object, String filePath) {
        logger.debug("Attempting to save object to file: " + filePath);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(object);

            logger.info("File saved successfully: " + filePath);
            System.out.println("Дані успішно збережено у файл: " + filePath);

        } catch (IOException e) {
            logger.error("Error saving to file: " + filePath, e);
            System.err.println("Помилка під час збереження файлу: " + e.getMessage());
        }
    }
    public Object loadObject(String filePath) {
        logger.debug("Attempting to read file: " + filePath);

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Object obj = ois.readObject();
            logger.info("File read successfully: " + filePath);
            return obj;
        } catch (IOException e) {
            logger.error("IO Error while reading file: " + filePath, e);
            System.err.println("Помилка читання файлу (IOException): " + e.getMessage());
            return null;
        } catch (ClassNotFoundException e) {
            logger.error("Class not found in file: " + filePath, e);
            System.err.println("Помилка: Клас об'єкта у файлі не знайдено.");
            return null;
        }
    }
}