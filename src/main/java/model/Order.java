package model;

public class Order {
    private final int id;
    private Driver driver;
    private Vehicle vehicle;
    private double km;
    private int minutes;
    private double price;
    private OrderStatus status;
    private static int counter = 0;

    public Order(Driver driver, Vehicle vehicle, double km, int minutes, double price) {
        this.driver = driver;
        this.vehicle = vehicle;
        this.km = km;
        this.minutes = minutes;
        this.price = price;
        counter++;
        this.id = counter;
        status = OrderStatus.NEW;
    }

    public int getId() {
        return id;
    }

    public Driver getDriver() {
        return driver;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public double getKm() {
        return km;
    }

    public int getMinutes() {
        return minutes;
    }

    public double getPrice() {
        return price;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString(){
        return String.format("Заказ №%d | %s | %s (%s) | %.1f км | %.2f | %s", id, driver.getName(), vehicle.getBrand(), vehicle.getPlateNumber(), km, price, status.getTitle());
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Order other = (Order) o;
        return id == other.id;
    }


}
