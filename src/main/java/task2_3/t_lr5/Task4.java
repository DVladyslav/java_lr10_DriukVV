package task2_3.t_lr5;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task4 {

    public HashMap<String, Integer> countTags(String urlString) throws IOException {
        System.out.println("   > Підключення до " + urlString + "...");

        Document doc = Jsoup.connect(urlString)
                .userAgent("Mozilla/5.0")
                .get();

        System.out.println("   > Отримано сторінку: " + doc.title());
        System.out.println("   > Йде підрахунок тегів...");
        HashMap<String, Integer> tagCounts = new HashMap<>();
        Elements allElements = doc.getAllElements();

        for (Element el : allElements) {
            String tagName = el.tagName().toLowerCase();
            tagCounts.put(tagName, tagCounts.getOrDefault(tagName, 0) + 1);
        }

        System.out.println("   > Підрахунок завершено. Знайдено " + tagCounts.size() + " унікальних тегів.");
        return tagCounts;
    }

    public void printAlphabetically(Map<String, Integer> map) {
        System.out.println("\n--- 4a: Теги в лексикографічному порядку");
        TreeMap<String, Integer> sortedMap = new TreeMap<>(map);
        sortedMap.forEach((tag, count) -> System.out.println(tag + ": " + count));
    }

    public void printByFrequency(Map<String, Integer> map) {
        System.out.println("\n--- 4b: Теги в порядку зростання за частотою");
        map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }
}