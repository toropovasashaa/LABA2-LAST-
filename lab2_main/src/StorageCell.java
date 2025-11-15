public class StorageCell {
    private int cellNumber;
    private double capacity;
    private boolean isOccupied;
    private Baggage baggage;

    public StorageCell(int cellNumber, double capacity) {
        this.cellNumber = cellNumber;
        this.capacity = capacity;
        this.isOccupied = false;
        this.baggage = null;
    }

    // Метод очистки вместо finalize
    public void cleanup() {
        System.out.println("Ячейка хранения №" + cellNumber + " очищена");
        if (this.baggage != null) {
            System.out.println("Багаж " + this.baggage.getBaggageId() + " удален из ячейки");
            this.baggage = null;
        }
        this.isOccupied = false;
    }

    public void placeBaggage(Baggage baggage) throws IllegalArgumentException {
        if (isOccupied) {
            throw new IllegalArgumentException("Ячейка уже занята");
        }
        if (baggage.getWeight() > capacity) {
            throw new IllegalArgumentException("Вес багажа превышает вместимость ячейки");
        }
        if (baggage.getWeight() > 30) {
            throw new IllegalArgumentException("Вес багажа превышает максимально допустимый вес 30 кг");
        }

        this.baggage = baggage;
        this.isOccupied = true;
        baggage.setStatus(BaggageStatus.IN_STORAGE);
    }

    public Baggage removeBaggage() throws IllegalArgumentException {
        if (!isOccupied) {
            throw new IllegalArgumentException("Ячейка пуста");
        }

        Baggage removedBaggage = this.baggage;
        this.baggage = null;
        this.isOccupied = false;
        removedBaggage.setStatus(BaggageStatus.ISSUED);
        return removedBaggage;
    }

    // Геттеры
    public int getCellNumber() {
        return cellNumber;
    }

    public double getCapacity() {
        return capacity;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Baggage getBaggage() {
        return baggage;
    }

    @Override
    public String toString() {
        String status = isOccupied ? "Занята" : "Свободна";
        String baggageInfo = isOccupied ? ", Багаж: " + baggage.getOwnerName() : "";
        return String.format("Ячейка №%d, Вместимость: %.1f кг, Статус: %s%s",
                cellNumber, capacity, status, baggageInfo);
    }
}