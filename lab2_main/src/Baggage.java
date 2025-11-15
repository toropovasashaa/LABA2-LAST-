public class Baggage {
    private int baggageId;
    private double weight;
    private String ownerName;
    private BaggageType baggageType;
    private BaggageStatus status;

    public Baggage(int baggageId, double weight, String ownerName, BaggageType baggageType) {
        this.baggageId = baggageId;
        this.weight = weight;
        this.ownerName = ownerName;
        this.baggageType = baggageType;
        this.status = BaggageStatus.ACCEPTED;
    }

    // Геттеры и сеттеры
    public int getBaggageId() {
        return baggageId;
    }

    public void setBaggageId(int baggageId) {
        this.baggageId = baggageId;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public BaggageType getBaggageType() {
        return baggageType;
    }

    public void setBaggageType(BaggageType baggageType) {
        this.baggageType = baggageType;
    }

    public BaggageStatus getStatus() {
        return status;
    }

    public void setStatus(BaggageStatus status) {
        this.status = status;
    }

    public double calculateStorageCost(int hours) {
        double baseCost = 50;
        double weightCost = this.weight * 2;
        double typeMultiplier = getTypeMultiplier();
        return (baseCost + weightCost) * typeMultiplier * hours;
    }

    private double getTypeMultiplier() {
        switch (this.baggageType) {
            case SUITCASE: return 1.0;
            case BACKPACK: return 0.8;
            case PACKAGE: return 0.6;
            case BOX: return 0.7;
            case SPORTS_EQUIPMENT: return 1.5;
            default: return 1.0;
        }
    }

    @Override
    public String toString() {
        return String.format("Багаж ID: %d, Владелец: %s, Тип: %s, Вес: %.1f кг, Статус: %s",
                baggageId, ownerName, baggageType.getDescription(), weight, status.getDescription());
    }
}