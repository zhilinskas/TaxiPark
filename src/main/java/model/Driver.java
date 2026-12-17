package model;

import exception.InvalidDriverDataException;

public class Driver {
    private String name;
    private int age;
    private int experience; //стаж в годах
    private double rating;


    public Driver(String name, int age, int experience, double rating) {
        setName(name);
        setAge(age);
        setExperience(experience);
        setRating(rating);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getExperience() {
        return experience;
    }

    public double getRating() {
        return rating;
    }

    public void setAge(int age) {
        if (age < 18) {
            throw new InvalidDriverDataException("Возраст не может быть меньше 18");
        } else {
            this.age = age;
        }
    }

    public void setRating(double rating) {
        if (rating < 1 || rating > 5) {
            throw new InvalidDriverDataException("Рейтинг должен быть от 1 до 5");
        } else {
            this.rating = rating;
        }
    }

    public void setExperience(int experience) {
        if (experience < 3) {
            throw new InvalidDriverDataException("Стаж не может быть меньше 3 лет");
        } else {
            this.experience = experience;
        }
    }

    public void setName(String name) {
        if (!isValidName(name)) {
            throw new InvalidDriverDataException("Имя должно состоять из букв и быть не короче 2 символов");
        }
        this.name = name.trim();


    }

    public static boolean isValidName(String name) {
        if (name == null) {
            return false;
        }

        String clean = name.trim();

        if (clean.length() < 2) {
            return false;
        }

        for (char ch : clean.toCharArray()) {
            if (!Character.isLetter(ch) && ch != '-' && ch != ' ') {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() { //Водитель: Иван, 30 лет, стаж 8 лет, рейтинг 4.8
        String result = String.format("Водитель: %s, %s лет, стаж %s лет, рейтинг %s", name, age, experience, rating);
        return result;
    }
}