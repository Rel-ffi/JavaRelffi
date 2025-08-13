package Hw1;

public class Vehicle {
    private String brand;
    private int year;
    private String description;
    private void beep() {
        System.out.println(brand + " BEEEP!");
    }

    public Vehicle(String brand, int year, String description) {
        this.brand = brand;
        this.year = year;
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

//    @Override
//    public String toString() {
//        return "Vehicle{" +
//                "brand='" + brand + '\'' +
//                ", year=" + year +
//                ", description='" + description + '\'' +
//                '}';
//    }
}
