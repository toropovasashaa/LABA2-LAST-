// Перечисление для типов багажа
public enum BaggageType {
    SUITCASE("Чемодан"),
    BACKPACK("Рюкзак"),
    PACKAGE("Пакет"),
    BOX("Коробка"),
    SPORTS_EQUIPMENT("Спортивное снаряжение");

    private final String description;

    BaggageType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}