package model;

public class Minivan extends Vehicle {
    public Minivan(String brand, String plateNumber, int year) {
        super(brand, plateNumber, year);
    }

    @Override
    public double getTariffPerKm() {
        return 45;
    }

    @Override
    public String getClassName() {
        return "Минивэн";
    }
}
