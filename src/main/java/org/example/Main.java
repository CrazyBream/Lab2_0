package org.example;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    static int reverseNumber(int number) {
        String s = String.valueOf(number);
        String reversed = new StringBuilder(s).reverse().toString();
        return Integer.parseInt(reversed);
    }

    static void task1() {

        Random random = new Random();

        int number = 100 + random.nextInt(900);

        System.out.println("Згенероване тризначне число: " + number);

        String numStr = String.valueOf(number);
        System.out.println("Рядкове представлення: \"" + numStr + "\"");

        int reversed = reverseNumber(number);

        System.out.println("Число після заміни порядку цифр: " + reversed);
        System.out.println();
    }

    static String replaceWordsByLength(String text, int targetLength, String replacement) {
        StringBuilder result = new StringBuilder();
        Pattern pattern = Pattern.compile("[\\p{L}']+|[^\\p{L}']+");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String token = matcher.group();
            if (token.matches("[\\p{L}']+") && token.length() == targetLength) {
                result.append(replacement);
            } else {
                result.append(token);
            }
        }
        return result.toString();
    }

    static void task2() {

        String text = "Java є мовою програмування. Вона широко використовується для розробки "
                + "програм різного рівня складності.\n"
                + "Цей код демонструє обробку тексту за допомогою рядків.\n"
                + "Кожне слово може бути замінене або залишено без змін.";

        System.out.println("Текст ДО обробки");
        System.out.println(text);
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть довжину слів для заміни: ");
        int targetLength = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Введіть рядок-замінник: ");
        String replacement = scanner.nextLine();

        System.out.println();
        System.out.println("Вхідні параметри:");
        System.out.println("  Довжина слів для заміни: " + targetLength);
        System.out.println("  Рядок-замінник: \"" + replacement + "\"");
        System.out.println();

        String processedText = replaceWordsByLength(text, targetLength, replacement);

        System.out.println("Текст ПІСЛЯ обробки");
        System.out.println(processedText);
        System.out.println();
    }

    public static void main(String[] args) {
        task1();
        task2();
    }
}
