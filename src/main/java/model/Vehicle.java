package model;

public abstract class Vehicle implements Payable {
    private String brand; //марка
    private String plateNumber; //номер
    private int year; //год выпуска

    public Vehicle(String brand, String plateNumber, int year) {
        this.brand = brand;
        this.plateNumber = plateNumber;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() { //Машина: Toyota Camry, номер А123ВС, 2018 год, тариф "Эконом".
        String result = String.format("Машина: %s, номер %s, %s год, тариф \"%s\".", brand, plateNumber, year,getClassName());
        return result;
    }

    @Override
    public double calculatePrice(double km) {
        return km*getTariffPerKm();
    }

    public abstract double getTariffPerKm();

    public abstract String getClassName();
}
