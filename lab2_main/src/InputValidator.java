import java.util.Scanner;

public class InputValidator {
    private static Scanner scanner = new Scanner(System.in);

    public static String getStringInput(String prompt, int minLength) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.length() >= minLength) {
                return input;
            }
            System.out.printf("Введите минимум %d символа%n", minLength);
        }
    }

    public static int getPositiveInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                if (value > 0) {
                    return value;
                }
                System.out.println("Число должно быть положительным");
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите целое число");
            }
        }
    }

    public static double getPositiveDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if (value > 0) {
                    return value;
                }
                System.out.println("Число должно быть больше 0");
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите число");
            }
        }
    }

    public static BaggageType getBaggageType() {
        System.out.println("\nТипы багажа:");
        BaggageType[] types = BaggageType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d. %s%n", i + 1, types[i].getDescription());
        }

        while (true) {
            try {
                System.out.print("Выберите тип багажа (1-5): ");
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= 1 && choice <= types.length) {
                    return types[choice - 1];
                }
                System.out.println("Неверный выбор");
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите число");
            }
        }
    }

    public static void waitForEnter() {
        System.out.print("\nНажмите Enter для продолжения...");
        scanner.nextLine();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}