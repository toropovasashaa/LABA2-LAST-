// Перечисление для статусов багажа
public enum BaggageStatus {
    ACCEPTED("Принят"),
    IN_STORAGE("На хранении"),
    ISSUED("Выдан"),
    LOST("Утерян");

    private final String description;

    BaggageStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}