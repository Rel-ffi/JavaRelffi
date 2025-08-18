package UserTask2;

import Vehicle.BRAND;

public class Car {
    private BRAND model;
    private int year;
    private int power;

    public Car(BRAND model, int year, int power) {
        this.model = model;
        this.year = year;
        this.power = power;
    }

    public BRAND getModel() {
        return model;
    }

    public void setModel(BRAND model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = power;
    }

    @Override
    public String toString() {
        return "{" +
                "model=" + model +
                ", year=" + year +
                ", power=" + power +
                '}';
    }
}
