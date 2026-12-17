package model;

public class EconomyCar extends Vehicle {
    public EconomyCar(String brand, String plateNumber, int year) {
        super(brand, plateNumber, year);
    }

    @Override
    public double getTariffPerKm() {
        return 25;
    }

    @Override
    public String getClassName() {
        return "Эконом";
    }
}
