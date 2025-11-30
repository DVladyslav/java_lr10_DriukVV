package task1;

import java.lang.reflect.Field;
import java.util.Scanner;

public class ReflectionTask {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== Завдання №1. Робота з рефлексією ===");
        System.out.println("\nРядок створений та проініціалізований як строковий літерал:");
        String sLiteral = "This is a string literal BEFORE changes";
        System.out.println("Рядок до зміни: " + sLiteral);
        modifyString(sLiteral, "This is a string literal AFTER changes");
        System.out.println("Рядок після зміни: " + sLiteral);
        System.out.println("\nРядок створений та проініціалізований введенням з клавіатури:");
        System.out.print("Введіть початковий рядок: ");
        String sInput = scanner.nextLine();
        System.out.print("Введіть нове значення для цього рядка: ");
        String sNewValue = scanner.nextLine();
        System.out.println("Рядок до зміни: " + sInput);
        modifyString(sInput, sNewValue);
        System.out.println("Рядок після зміни: " + sInput);
    }

    private static void modifyString(String target, String newContent) {
        try {
            Class<?> stringClass = String.class;
            Field valueField = stringClass.getDeclaredField("value");
            valueField.setAccessible(true);
            Field coderField = stringClass.getDeclaredField("coder");
            coderField.setAccessible(true);
            Object newValue = valueField.get(newContent);
            Object newCoder = coderField.get(newContent);
            valueField.set(target, newValue);
            coderField.set(target, newCoder);

        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Помилка рефлексії: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Сталася непередбачена помилка: " + e.getMessage());
        }
    }
}