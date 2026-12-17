package storage;

import exception.InvalidDriverDataException;
import model.Driver;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DriverFileStorage {
    public static void saveDrivers(List<Driver> drivers, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Driver d : drivers) {
                writer.write(d.getName() + ";" + d.getAge() + ";" + d.getExperience() + ";" + d.getRating());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }

    public static List<Driver> loadDrivers(String fileName) {
        List<Driver> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String[] parts = line.split(";");            // режем строку на кусочки
                try {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    int experience = Integer.parseInt(parts[2]);
                    double rating = Double.parseDouble(parts[3]);
                    result.add(new Driver(name, age, experience, rating));
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Строка " + lineNumber + " повреждена: " + e.getMessage());
                } catch (InvalidDriverDataException e) {
                    System.out.println("Строка " + lineNumber + " не прошла проверку: " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
        return result;
    }
}
