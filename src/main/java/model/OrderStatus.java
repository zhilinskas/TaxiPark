package model;

public enum OrderStatus {
    NEW("Новый"),
    IN_PROGRESS("В пути"),
    DONE("Завершён"),
    CANCELLED("Отменён");

    private final String title;

    OrderStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
