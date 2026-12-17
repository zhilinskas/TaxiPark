import exception.InvalidDriverDataException;
import model.*;
import repository.Repository;
import service.InputHelper;
import service.ReceiptPrinter;
import service.TripService;
import storage.DriverFileStorage;

import java.util.*;

import static model.OrderStatus.CANCELLED;
import static model.OrderStatus.DONE;

public class Main {

    private static final String DRIVERS_FILE = "drivers.csv";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Driver> drivers = new ArrayList<>();


        List<Driver> savedDrivers = DriverFileStorage.loadDrivers(DRIVERS_FILE);
        drivers.addAll(savedDrivers);
        if (!savedDrivers.isEmpty()) {
            System.out.println("Загружено водителей: " + drivers.size());
        }

        Vehicle c1 = new EconomyCar("Camry", "А222АА", 2022);
        Vehicle c2 = new ComfortCar("Corolla", "У555УР", 2014);
        Vehicle c3 = new Minivan("Civic", "А275РН", 2015);


        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(c1);
        vehicles.add(c2);
        vehicles.add(c3);

        Repository<Order> orderRepo = new Repository<>();


        while (true) {

            System.out.println("\n=== ТАКСОПАРК ===");
            System.out.println("1. Рассчитать стоимость поездки");
            System.out.println("2. Показать все заказы");
            System.out.println("3. Отменить заказ");
            System.out.println("4. Заказы по цене (по убыванию)");
            System.out.println("5. Заказы по водителям");
            System.out.println("6. Добавить водителя");
            System.out.println("7. Сохранить водителей в файл");
            System.out.println("8. Загрузить водителей из файла");
            System.out.println("9. Выход");


            int choice = InputHelper.readInt(sc, "Ваш выбор:", 1, 9);
            switch (choice) {
                case 1:
                    if (drivers.isEmpty()) {
                        System.out.println("Сначала добавьте водителя");
                        break;
                    }
                    double km = InputHelper.readDouble(sc, "Введите расстояние (км):", 0.1, 5000);

                    for (int i = 0; i < vehicles.size(); i++) {
                        System.out.println((i + 1) + ". " + (vehicles.get(i)));
                    }

                    int carChoice = InputHelper.readInt(sc, "Выберите автомобиль:", 1, vehicles.size());
                    Vehicle vehicle = vehicles.get(carChoice - 1);

                    for (int i = 0; i < drivers.size(); i++) {
                        System.out.println((i + 1) + ". " + (drivers.get(i)));
                    }
                    int driverChoice = InputHelper.readInt(sc, "Выберите водителя:", 1, drivers.size());
                    Driver driver = drivers.get(driverChoice - 1);

                    int minutes = InputHelper.readInt(sc, "Введите ожидание (мин):", 0, 600);
                    double finalPrice = TripService.calculateTripPrice(vehicle, km, minutes);

                    Order order = new Order(driver, vehicle, km, minutes, finalPrice);
                    orderRepo.add(order);
                    System.out.println(order + "\n");

                    System.out.println(ReceiptPrinter.buildReceipt(vehicle, km, minutes, finalPrice));

                    break;
                case 2:
                    if (orderRepo.isEmpty()) {
                        System.out.println("Заказов пока нет");
                    }
                    for (Order o : orderRepo.getAll()) {
                        System.out.println(o);
                    }
                    break;
                case 3:
                    int orderDelete = InputHelper.readInt(sc, "Какой заказ хотели бы отменить?", 1, 10000);
                    Order orderFound = null;
                    for (Order o : orderRepo.getAll()) {
                        if (o.getId() == orderDelete) {
                            orderFound = o;
                            break;
                        }
                    }
                    if (orderFound == null) {
                        System.out.println("Заказ не найден");
                    } else if (orderFound.getStatus() == DONE || orderFound.getStatus() == CANCELLED) {
                        System.out.println("Отменить нельзя");
                    } else {
                        orderFound.setStatus(CANCELLED);
                        System.out.println("Заказ отменен");
                    }
                    break;
                case 4:
                    List<Order> sorted = orderRepo.getAll();
                    sorted.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));
                    if (sorted.isEmpty()) {
                        System.out.println("Заказов пока нет");
                    }
                    for (Order o : sorted) {
                        System.out.println(o);
                    }
                    break;
                case 5:
                    if (orderRepo.isEmpty()) {
                        System.out.println("Заказов пока нет");
                    }
                    Map<Driver, List<Order>> ordersByDrivers = new HashMap<>();
                    for (Order o : orderRepo.getAll()) {
                        ordersByDrivers.computeIfAbsent(o.getDriver(), k -> new ArrayList<>()).add(o);
                    }
                    for (Map.Entry<Driver, List<Order>> e : ordersByDrivers.entrySet()) {
                        double sum = 0;
                        for (Order o : e.getValue()) {
                            if (o.getStatus() != CANCELLED) {
                                sum += o.getPrice();
                            }
                        }
                        System.out.printf("%s: заказов %d, сумма %.2f%n", e.getKey().getName(), e.getValue().size(), sum);
                    }
                    break;
                case 6:
                    sc.nextLine();
                    String name;
                    while (true) {
                        System.out.println("Введите имя водителя:");
                        name = sc.nextLine();
                        if (Driver.isValidName(name)) {
                            break;
                        }
                        System.out.println("Имя должно состоять из букв и быть не короче 2 символов");
                    }
                    int age = InputHelper.readInt(sc, "Введите возраст водителя: ", 18, 120);
                    int experience = InputHelper.readInt(sc, "Введите стаж водителя: ", 3, 80);
                    double rating = InputHelper.readDouble(sc, "Введите рейтинг водителя: ", 1, 5);

                    try {
                        Driver newDriver = new Driver(name, age, experience, rating);
                        drivers.add(newDriver);
                        System.out.println("Водитель добавлен!");
                    } catch (InvalidDriverDataException e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;
                case 7:
                    DriverFileStorage.saveDrivers(drivers, DRIVERS_FILE);
                    System.out.println("Сохранено");
                    break;
                case 8:
                    List<Driver> loaded = DriverFileStorage.loadDrivers(DRIVERS_FILE);
                    if (loaded.isEmpty()) {
                        System.out.println("Ничего не загружено, текущий список не изменён");
                    } else {
                        drivers.clear();
                        drivers.addAll(loaded);
                        System.out.println("Загружено водителей: " + loaded.size());
                    }
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Неверный пункт");
            }


        }


    }
}