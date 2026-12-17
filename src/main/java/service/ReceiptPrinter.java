package service;
import model.Vehicle;
public class ReceiptPrinter {

   public static String buildReceipt(Vehicle vehicle, double km, int minutes, double price) {  //печать чека
        StringBuilder stringBuilder = new StringBuilder();
        String kmText = String.format("%.1f", km);
        String priceText = String.format("%.2f", price);
        stringBuilder.append("===== ЧЕК =====")
                .append("\nМашина: ").append(vehicle.getBrand()).append(" ").append("(").append(vehicle.getPlateNumber()).append(")")
                .append("\nКласс: ").append(vehicle.getClassName())
                .append("\nРасстояние: ").append(kmText).append(" км")
                .append("\nОжидание: ").append(minutes).append(" минут")
                .append("\nИтого: ").append(priceText);

        return stringBuilder.toString();
    }
}
