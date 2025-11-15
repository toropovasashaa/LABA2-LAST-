import java.util.*;
import java.util.stream.Collectors;

public class RailwayStation {
    private static BaggageDepartment department;

    public static void main(String[] args) {
        department = new BaggageDepartment("Центральный вокзал");

        // Инициализация ячеек хранения
        initializeStorageCells();

        showMainMenu();
    }

    private static void initializeStorageCells() {
        department.addStorageCell(1, 30);
        department.addStorageCell(2, 20);
        department.addStorageCell(3, 50);
        department.addStorageCell(4, 15);
        department.addStorageCell(5, 25);
    }

    private static void showMainMenu() {
        while (true) {
            InputValidator.clearScreen();
            System.out.println("=".repeat(50));
            System.out.println("      СИСТЕМА БАГАЖНОГО ОТДЕЛЕНИЯ ВОКЗАЛА");
            System.out.println("=".repeat(50));
            System.out.println("1. Принять багаж");
            System.out.println("2. Разместить багаж в ячейку");
            System.out.println("3. Выдать багаж");
            System.out.println("4. Показать все ячейки хранения");
            System.out.println("5. Показать весь багаж");
            System.out.println("6. Статистика");
            System.out.println("7. Рассчитать стоимость хранения");
            System.out.println("8. Очистить систему");
            System.out.println("9. Выход");
            System.out.println("=".repeat(50));

            System.out.print("Выберите действие: ");
            String choice = new Scanner(System.in).nextLine();

            switch (choice) {
                case "1":
                    acceptBaggage();
                    break;
                case "2":
                    placeBaggageInCell();
                    break;
                case "3":
                    issueBaggage();
                    break;
                case "4":
                    showAllStorageCells();
                    break;
                case "5":
                    showAllBaggage();
                    break;
                case "6":
                    showStatistics();
                    break;
                case "7":
                    calculateStorageCost();
                    break;
                case "8":
                    cleanupSystem();
                    break;
                case "9":
                    department.cleanup();
                    System.out.println("Выход из системы...");
                    return;
                default:
                    System.out.println("Неверный выбор");
                    InputValidator.waitForEnter();
            }
        }
    }

    private static void acceptBaggage() {
        InputValidator.clearScreen();
        System.out.println("ПРИЕМ БАГАЖА");
        System.out.println("-".repeat(30));

        String ownerName = InputValidator.getStringInput("ФИО владельца: ", 2);
        double weight = InputValidator.getPositiveDouble("Вес багажа (кг): ");
        BaggageType baggageType = InputValidator.getBaggageType();

        try {
            Baggage baggage = department.acceptBaggage(weight, ownerName, baggageType);
            System.out.printf("%n✓ Багаж принят! ID: %d%n", baggage.getBaggageId());
        } catch (Exception e) {
            System.out.printf("%n✗ Ошибка: %s%n", e.getMessage());
        }

        InputValidator.waitForEnter();
    }

    private static void placeBaggageInCell() {
        InputValidator.clearScreen();
        System.out.println("РАЗМЕЩЕНИЕ БАГАЖА В ЯЧЕЙКУ");
        System.out.println("-".repeat(30));

        List<Baggage> acceptedBaggage = department.getBaggageList().stream()
                .filter(b -> b.getStatus() == BaggageStatus.ACCEPTED)
                .collect(Collectors.toList());

        if (acceptedBaggage.isEmpty()) {
            System.out.println("Нет принятого багажа для размещения");
            InputValidator.waitForEnter();
            return;
        }

        System.out.println("Принятый багаж:");
        for (Baggage baggage : acceptedBaggage) {
            System.out.printf("ID: %d, %s, %.1f кг%n",
                    baggage.getBaggageId(), baggage.getOwnerName(), baggage.getWeight());
        }

        int baggageId = InputValidator.getPositiveInt("Введите ID багажа: ");

        List<StorageCell> freeCells = department.getStorageCells().stream()
                .filter(cell -> !cell.isOccupied())
                .collect(Collectors.toList());

        if (freeCells.isEmpty()) {
            System.out.println("Нет свободных ячеек");
            InputValidator.waitForEnter();
            return;
        }

        System.out.println("\nСвободные ячейки:");
        for (StorageCell cell : freeCells) {
            System.out.printf("Ячейка №%d, Вместимость: %.1f кг%n",
                    cell.getCellNumber(), cell.getCapacity());
        }

        int cellNumber = InputValidator.getPositiveInt("Введите номер ячейки: ");

        if (department.placeBaggageInCell(baggageId, cellNumber)) {
            System.out.printf("%n✓ Багаж размещен в ячейке №%d%n", cellNumber);
        } else {
            System.out.println("\n✗ Не удалось разместить багаж");
        }

        InputValidator.waitForEnter();
    }

    private static void issueBaggage() {
        InputValidator.clearScreen();
        System.out.println("ВЫДАЧА БАГАЖА");
        System.out.println("-".repeat(30));

        List<StorageCell> occupiedCells = department.getStorageCells().stream()
                .filter(StorageCell::isOccupied)
                .collect(Collectors.toList());

        if (occupiedCells.isEmpty()) {
            System.out.println("Нет занятых ячеек");
            InputValidator.waitForEnter();
            return;
        }

        System.out.println("Занятые ячейки:");
        for (StorageCell cell : occupiedCells) {
            System.out.printf("Ячейка №%d: %s%n",
                    cell.getCellNumber(), cell.getBaggage().getOwnerName());
        }

        int cellNumber = InputValidator.getPositiveInt("Введите номер ячейки для выдачи: ");

        Baggage baggage = department.issueBaggage(cellNumber);
        if (baggage != null) {
            System.out.printf("%n✓ Багаж выдан: %s%n", baggage.getOwnerName());
        } else {
            System.out.println("\n✗ Не удалось выдать багаж");
        }

        InputValidator.waitForEnter();
    }

    private static void showAllStorageCells() {
        InputValidator.clearScreen();
        System.out.println("ЯЧЕЙКИ ХРАНЕНИЯ");
        System.out.println("-".repeat(30));

        for (StorageCell cell : department.getStorageCells()) {
            System.out.println(cell);
        }

        InputValidator.waitForEnter();
    }

    private static void showAllBaggage() {
        InputValidator.clearScreen();
        System.out.println("ВЕСЬ БАГАЖ");
        System.out.println("-".repeat(30));

        List<Baggage> baggageList = department.getBaggageList();
        if (baggageList.isEmpty()) {
            System.out.println("Багаж отсутствует");
        } else {
            for (Baggage baggage : baggageList) {
                System.out.println(baggage);
            }
        }

        InputValidator.waitForEnter();
    }

    private static void showStatistics() {
        InputValidator.clearScreen();
        System.out.println("СТАТИСТИКА");
        System.out.println("-".repeat(30));

        Map<String, Integer> stats = department.getStatistics();
        System.out.printf("Всего ячеек: %d%n", stats.get("totalCells"));
        System.out.printf("Занято ячеек: %d%n", stats.get("occupiedCells"));
        System.out.printf("Свободно ячеек: %d%n", stats.get("freeCells"));
        System.out.printf("Всего багажа: %d%n", stats.get("totalBaggage"));

        InputValidator.waitForEnter();
    }

    private static void calculateStorageCost() {
        InputValidator.clearScreen();
        System.out.println("РАСЧЕТ СТОИМОСТИ ХРАНЕНИЯ");
        System.out.println("-".repeat(30));

        List<Baggage> baggageList = department.getBaggageList();
        if (baggageList.isEmpty()) {
            System.out.println("Нет багажа для расчета");
            InputValidator.waitForEnter();
            return;
        }

        System.out.println("Весь багаж:");
        for (Baggage baggage : baggageList) {
            System.out.printf("ID: %d, %s%n", baggage.getBaggageId(), baggage.getOwnerName());
        }

        int baggageId = InputValidator.getPositiveInt("Введите ID багажа: ");
        int hours = InputValidator.getPositiveInt("Введите количество часов хранения: ");

        Baggage selectedBaggage = null;
        for (Baggage baggage : baggageList) {
            if (baggage.getBaggageId() == baggageId) {
                selectedBaggage = baggage;
                break;
            }
        }

        if (selectedBaggage != null) {
            double cost = selectedBaggage.calculateStorageCost(hours);
            System.out.printf("%nСтоимость хранения: %.2f руб.%n", cost);
        } else {
            System.out.println("\nБагаж с таким ID не найден");
        }

        InputValidator.waitForEnter();
    }

    private static void cleanupSystem() {
        InputValidator.clearScreen();
        System.out.println("ОЧИСТКА СИСТЕМЫ");
        System.out.println("-".repeat(30));

        department.cleanup();
        System.out.println("✓ Система полностью очищена");

        // Повторная инициализация ячеек
        initializeStorageCells();
        System.out.println("✓ Ячейки хранения переинициализированы");

        InputValidator.waitForEnter();
    }
}