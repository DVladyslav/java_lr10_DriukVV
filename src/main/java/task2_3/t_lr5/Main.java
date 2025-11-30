package task2_3.t_lr5;

import org.apache.log4j.Logger;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class);
    private static final ResourceManager manager = ResourceManager.INSTANCE;

    public static void main(String[] args) {
        logger.info(">>> APP START <<<");

        Scanner scanner = new Scanner(System.in);
        FileHandler fileHandler = new FileHandler();
        Task1 task1 = new Task1();
        Task3 task3 = new Task3();
        Task4 task4 = new Task4();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n" + "=".repeat(30));
            System.out.println(manager.getString("menu.title"));
            System.out.println(manager.getString("menu.task1"));
            System.out.println(manager.getString("menu.lang"));
            System.out.println(manager.getString("menu.task3"));
            System.out.println(manager.getString("menu.task4"));
            System.out.println(manager.getString("menu.exit"));
            System.out.print(manager.getString("menu.choice"));
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                logger.debug("User menu choice: " + choice);

                switch (choice) {
                    case 1:
                        runTask1(scanner, fileHandler, task1);
                        break;
                    case 2:
                        changeLanguage(scanner);
                        break;
                    case 3:
                        runTask3(scanner, task3, fileHandler);
                        break;
                    case 4:
                        runTask4(scanner, fileHandler, task4);
                        break;
                    case 0:
                        isRunning = false;
                        logger.info("User initiated exit");
                        System.out.println(manager.getString("msg.finish"));
                        break;
                    default:
                        logger.warn("Invalid menu choice: " + choice);
                        System.err.println(manager.getString("msg.err.invalid"));
                        break;
                }
            } catch (InputMismatchException e) {
                logger.error("Input mismatch in main menu", e);
                System.err.println(manager.getString("msg.err.number"));
                scanner.nextLine();
            }
        }
        scanner.close();
        logger.info(">>> APP STOP <<<");
    }

    private static void changeLanguage(Scanner scanner) {
        System.out.println(manager.getString("lang.select"));
        System.out.println("1 - English");
        System.out.println("2 - Українська");
        System.out.println("3 - Polski");
        System.out.print("-> ");

        try {
            String lang = scanner.nextLine();
            switch (lang) {
                case "1" -> {
                    manager.changeResource(new Locale("en", "US"));
                    logger.info("Language changed to English");
                }
                case "2" -> {
                    manager.changeResource(new Locale("uk", "UA"));
                    logger.info("Language changed to Ukrainian");
                }
                case "3" -> {
                    manager.changeResource(new Locale("pl", "PL"));
                    logger.info("Language changed to Polish");
                }
                default -> {
                    System.err.println(manager.getString("msg.err.invalid"));
                    return;
                }
            }
            System.out.println(manager.getString("lang.change"));
        } catch (Exception e) {
            logger.error("Error changing language", e);
            System.err.println("Error changing language");
        }
    }

    private static void runTask1(Scanner scanner, FileHandler fileHandler, Task1 task1) {
        System.out.println("\n--- Task 1 ---");
        try {
            System.out.print("Path (.txt): ");
            String inputPath = scanner.nextLine();
            String resultLine = task1.findMaxWordLine(inputPath);
            if (resultLine == null || resultLine.isEmpty()) {
                System.out.println("File empty/not found");
                return;
            }
            System.out.println("Result: " + resultLine);
            System.out.print("Save (.dat): ");
            String outputPath = scanner.nextLine();
            fileHandler.saveObject(resultLine, outputPath);
        } catch (Exception e) {
            System.err.println("Error Task 1: " + e.getMessage());
        }
    }

    private static void runTask3(Scanner scanner, Task3 task3, FileHandler fileHandler) {
        logger.info("Task 3 Started");
        System.out.println("\n" + manager.getString("t3.title"));
        try {
            System.out.print(manager.getString("t3.key.prompt"));
            String keyInput = scanner.nextLine();
            if (keyInput.isEmpty()) {
                logger.warn("Empty encryption key provided");
                System.err.println(manager.getString("t3.key.empty"));
                return;
            }
            char keySymbol = keyInput.charAt(0);

            logger.debug("Encryption key: '" + keySymbol + "' (code: " + (int) keySymbol + ")");
            System.out.println(manager.getString("t3.key.info") + "'" + keySymbol + "' = " + (int) keySymbol);

            System.out.println(manager.getString("t3.src.title"));
            System.out.println(manager.getString("t3.src.console"));
            System.out.println(manager.getString("t3.src.file"));
            System.out.print(manager.getString("menu.choice"));

            int sourceChoice = scanner.nextInt();
            scanner.nextLine();

            String inputString;
            if (sourceChoice == 1) {
                System.out.print(manager.getString("t3.inp.string"));
                inputString = scanner.nextLine();
            } else if (sourceChoice == 2) {
                System.out.print(manager.getString("t3.inp.path"));
                String txtPath = scanner.nextLine();
                try (BufferedReader reader = new BufferedReader(new FileReader(txtPath))) {
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line).append(System.lineSeparator());
                    }
                    inputString = sb.toString();
                    logger.info("Successfully read file: " + txtPath);
                    System.out.println(manager.getString("t3.read.ok"));
                }
            } else {
                logger.warn("Invalid source choice in Task 3: " + sourceChoice);
                System.err.println(manager.getString("msg.err.invalid"));
                return;
            }

            System.out.println(manager.getString("t3.proc.enc"));
            String encryptedString = task3.encryptString(inputString, keySymbol);
            System.out.println(manager.getString("t3.res.enc") + encryptedString);

            System.out.print("\n" + manager.getString("t3.save.q"));
            String saveChoice = scanner.nextLine();
            if (saveChoice.equalsIgnoreCase("так") ||
                    saveChoice.equalsIgnoreCase("yes") ||
                    saveChoice.equalsIgnoreCase("y") ||
                    saveChoice.equalsIgnoreCase("tak")) {

                System.out.print(manager.getString("t3.save.path"));
                String outputPath = scanner.nextLine();
                fileHandler.saveObject(encryptedString, outputPath);
                System.out.println(manager.getString("t3.save.ok") + outputPath);
            } else {
                logger.info("User chose NOT to save the file: " + saveChoice);
                System.out.println(manager.getString("t3.save.fail"));
            }

            System.out.println("\n" + manager.getString("t3.proc.dec"));
            String decryptedString = task3.decryptString(encryptedString, keySymbol);
            System.out.println(manager.getString("t3.res.dec") + decryptedString);

            if (inputString.equals(decryptedString)) {
                logger.info("Encryption verification success");
                System.out.println(manager.getString("t3.check.ok"));
            } else {
                logger.error("Encryption verification FAILED");
                System.err.println(manager.getString("t3.check.fail"));
            }

        } catch (IOException e) {
            logger.error("IO Error in Task 3", e);
            System.err.println(manager.getString("msg.err.io") + e.getMessage());
        } catch (InputMismatchException e) {
            logger.error("Input mismatch in Task 3", e);
            System.err.println(manager.getString("msg.err.number"));
            scanner.nextLine();
        } catch (Exception e) {
            logger.error("Unknown Error in Task 3", e);
            System.err.println(manager.getString("msg.err.unknown") + e.getMessage());
        }
    }

    private static void runTask4(Scanner scanner, FileHandler fileHandler, Task4 task4) {
        System.out.println("\n" + manager.getString("t4.title"));
        try {
            System.out.print(manager.getString("t4.url"));
            String url = scanner.nextLine();
            if (!url.startsWith("http")) url = "https://" + url;

            HashMap<String, Integer> tagCounts = task4.countTags(url);
            if (tagCounts == null || tagCounts.isEmpty()) {
                System.out.println(manager.getString("t4.err.notags"));
                return;
            }
            task4.printAlphabetically(tagCounts);
            task4.printByFrequency(tagCounts);

            System.out.print("\n" + manager.getString("t4.save.q"));
            String saveChoice = scanner.nextLine();
            if (saveChoice.equalsIgnoreCase("yes") || saveChoice.equalsIgnoreCase("tak") || saveChoice.equalsIgnoreCase("так")) {
                System.out.print(manager.getString("t4.save.path"));
                fileHandler.saveObject(tagCounts, scanner.nextLine());
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}