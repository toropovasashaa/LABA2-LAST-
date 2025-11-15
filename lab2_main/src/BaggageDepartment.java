import java.util.*;
import java.util.stream.Collectors;

public class BaggageDepartment {
    private String departmentName;
    private List<StorageCell> storageCells;
    private List<Baggage> baggageList;
    private int nextBaggageId;

    public BaggageDepartment(String departmentName) {
        this.departmentName = departmentName;
        this.storageCells = new ArrayList<>();
        this.baggageList = new ArrayList<>();
        this.nextBaggageId = 1;
    }

    // Метод очистки вместо finalize
    public void cleanup() {
        System.out.println("Багажное отделение '" + departmentName + "' очищено");
        for (StorageCell cell : storageCells) {
            cell.cleanup();
        }
        storageCells.clear();
        baggageList.clear();
        nextBaggageId = 1;
    }

    public void addStorageCell(int cellNumber, double capacity) {
        StorageCell cell = new StorageCell(cellNumber, capacity);
        storageCells.add(cell);
    }

    public Baggage acceptBaggage(double weight, String ownerName, BaggageType baggageType) throws IllegalArgumentException {
        // Проверка веса
        if (weight <= 0) {
            throw new IllegalArgumentException("Вес багажа должен быть больше 0 кг");
        }
        if (weight > 30) {
            throw new IllegalArgumentException("Максимальный вес багажа не может превышать 30 кг");
        }

        Baggage baggage = new Baggage(nextBaggageId, weight, ownerName, baggageType);
        baggageList.add(baggage);
        nextBaggageId++;
        return baggage;
    }

    public StorageCell findFreeCell(double weight) {
        return storageCells.stream()
                .filter(cell -> !cell.isOccupied() && cell.getCapacity() >= weight)
                .findFirst()
                .orElse(null);
    }

    public boolean placeBaggageInCell(int baggageId, int cellNumber) {
        Baggage baggage = findBaggageById(baggageId);
        StorageCell cell = findCellByNumber(cellNumber);

        if (baggage != null && cell != null) {
            try {
                cell.placeBaggage(baggage);
                return true;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        return false;
    }

    public Baggage issueBaggage(int cellNumber) {
        StorageCell cell = findCellByNumber(cellNumber);
        if (cell != null && cell.isOccupied()) {
            try {
                Baggage baggage = cell.removeBaggage();
                baggageList.remove(baggage);
                return baggage;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        return null;
    }

    private Baggage findBaggageById(int baggageId) {
        return baggageList.stream()
                .filter(baggage -> baggage.getBaggageId() == baggageId)
                .findFirst()
                .orElse(null);
    }

    private StorageCell findCellByNumber(int cellNumber) {
        return storageCells.stream()
                .filter(cell -> cell.getCellNumber() == cellNumber)
                .findFirst()
                .orElse(null);
    }

    // Геттеры
    public String getDepartmentName() {
        return departmentName;
    }

    public List<StorageCell> getStorageCells() {
        return new ArrayList<>(storageCells);
    }

    public List<Baggage> getBaggageList() {
        return new ArrayList<>(baggageList);
    }

    public Map<String, Integer> getStatistics() {
        int totalCells = storageCells.size();
        long occupiedCells = storageCells.stream().filter(StorageCell::isOccupied).count();
        int totalBaggage = baggageList.size();

        Map<String, Integer> stats = new HashMap<>();
        stats.put("totalCells", totalCells);
        stats.put("occupiedCells", (int) occupiedCells);
        stats.put("freeCells", totalCells - (int) occupiedCells);
        stats.put("totalBaggage", totalBaggage);

        return stats;
    }
}