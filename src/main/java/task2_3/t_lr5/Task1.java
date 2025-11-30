package task2_3.t_lr5;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Task1 {

    public String findMaxWordLine(String inputPath) {
        String maxLine = "";
        int maxWords = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                String[] words = currentLine.trim().split("\\s+");
                if (words.length == 1 && words[0].isEmpty()) {
                    continue;
                }
                if (words.length > maxWords) {
                    maxWords = words.length;
                    maxLine = currentLine;
                }
            }
        } catch (IOException e) {
            System.err.println(ResourceManager.INSTANCE.getString("msg.err.io") + e.getMessage());
            return null;
        }
        return maxLine;
    }
}