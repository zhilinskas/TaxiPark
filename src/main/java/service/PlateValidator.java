package service;

public class PlateValidator {

    static boolean isValidPlate(String plate) {
        if (plate == null) {
            return false;
        }
        String clean = plate.trim();
        return clean.length() == 6 && clean.equals(clean.toUpperCase());
    }
}
