package service;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputHelper {
    public static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            try {
                System.out.println(prompt);
                int number = sc.nextInt();
                if (number < min || number > max) {
                    System.out.println("Введите число от " + min + " до " + max);
                } else {
                    return number;
                }
            } catch (InputMismatchException e) {
                System.out.println("Это не число");
                sc.nextLine();
            }
        }
    }

    public static double readDouble(Scanner sc, String prompt, double min, double max) {
        while (true) {
            try {
                System.out.println(prompt);
                double number = sc.nextDouble();
                if (number < min || number > max) {
                    System.out.printf("Введите число от %.1f до %.1f", min, max);
                } else {
                    return number;
                }
            } catch (InputMismatchException e) {
                System.out.println("Это не число");
                sc.nextLine();
            }
        }
    }
}
