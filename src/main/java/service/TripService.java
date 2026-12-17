package service;
import model.Vehicle;
public class TripService {

    public static final double landing = 100; //посадка
    public static final double ratePerMinute = 5; //тариф за минуту

    public static double calculateTripPrice(Vehicle vehicle, double km, int minutes) {
        return (landing + vehicle.calculatePrice(km) + minutes * ratePerMinute);

    }
}
