package model;

public class ComfortCar extends Vehicle {

    public ComfortCar(String brand, String plateNumber, int year) {
        super(brand, plateNumber, year);
    }

    @Override
    public double getTariffPerKm() {
        return 35;
    }

    @Override
    public String getClassName() {
        return "Комфорт";
    }
}
